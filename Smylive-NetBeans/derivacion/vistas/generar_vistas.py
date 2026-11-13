"""Materializa las JSP a partir de la matriz de prototipos."""
from collections import defaultdict
from html import escape as esc
from pathlib import Path
import base64
import re
import sys
from urllib.parse import quote

from matriz import ROOT, PREVIEWS, java_symbols, properties, screens, wireframes
from portal import frame_variable, navigation_data, next_actions

WEB = ROOT / "src/main/webapp"
CTX = "<%= request.getContextPath() %>"
CATALOGS = {
    "CitaBean.idProfesional": ("profesionales", "ProfesionalBean", "idProfesional", "nombres"),
    "HorarioBean.idProfesional": ("profesionales", "ProfesionalBean", "idProfesional", "nombres"),
    "horarios.HorarioBean.idProfesional": ("profesionales", "ProfesionalBean", "idProfesional", "nombres"),
    "ReservaTurnoBean.idPersonalMedico": ("especialistas", "EspecialistaBean", "idPersonalMedico", "nombres+apellidos"),
    "EspecialistaBean.idPersonalMedico": ("especialistas", "EspecialistaBean", "idPersonalMedico", "nombres+apellidos"),
    "DetallePlanTratamientoBean.idProcedimiento": ("procedimientos", "DetallePlanTratamientoBean", "idProcedimiento", "nombreProcedimiento"),
    "CitaBean.idHorario": ("horariosDisponibles", "HorarioBean", "idHorario", "horaInicio"),
    "ReprogramacionBean.idHorarioDestino": ("horariosDisponibles", "horarios.HorarioBean", "idHorario", "horaInicio"),
    "DevolucionBean.idInsumo": ("insumos", "InsumoBean", "idInsumo", "nombre"),
    "RequerimientoBean.idInsumo": ("insumos", "InsumoBean", "idInsumo", "nombre"),
    "OrdenCompraBean.idProveedor": ("proveedores", "ProveedorBean", "idProveedor", "razonSocial"),
}


def save(path, text):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(text, encoding="utf-8", newline="\n")


def url(destination, root=CTX):
    path, _, state = destination.partition("#")
    return f"{root}/{path}.jsp" + (f"?vista={quote(state)}" if state else "")


def simple(bean):
    return bean.rsplit(".", 1)[-1]


def fq(bean):
    return "pe.com.smylive.bean." + bean


def item_attr(bean):
    return bean.replace(".", "_")


def getter(item, prop):
    return item + ".get" + prop[0].upper() + prop[1:] + "()"


class View:
    def __init__(self, screen, frames, routes):
        self.screen = screen
        self.children = frames[screen.frame][2]
        self.routes = routes
        self.ids = set()
        self.beans = set()
        self.counter = 0
        self.fields = []

    def field_id(self, prop):
        if not prop or prop in self.ids:
            return ""
        self.ids.add(prop)
        return f' id="{prop}"'

    def value(self, binding):
        bean, props = properties(binding)
        if not bean:
            return []
        self.beans.add(bean)
        item = f"b_{item_attr(bean)}"
        return [f"({item} == null ? null : (Object) {getter(item, prop)})" for prop in props]

    def field(self, label, binding, kind, options="", row=None):
        bean, props = properties(binding)
        prop = props[0] if props else ""
        attr = self.field_id(prop) + (f' name="{prop}"' if prop else "")
        if bean:
            self.fields.append((bean, prop, kind))
        else:
            attr += ' data-sin-vinculo="true"'
        options = options.split(";") if options else []
        val = self.value(binding)
        if row is not None and kind not in {"label", "output", "remove"}:
            val = []
        expr = f"<%= valorInput({val[0]}, \"{kind}\") %>" if val else ""
        name = esc(label, quote=True)
        aria = f' aria-label="{name}"' if label else ' aria-label="Valor"'
        if kind == "radio":
            # A single ID identifies the group. Labels wrap individual options.
            options_html = []
            local_group = f"local-{len(self.ids)}-{self.counter}"
            self.counter += 1
            for i, option in enumerate(options):
                radio = (f' name="{prop}"' if prop else f' data-local-radio="{local_group}"') + (
                    self.field_id(prop) if i > 0 else (f' id="{prop}"' if f'id="{prop}"' in attr else ""))
                checked = f'<%= "{jstr(option)}".equals({val[0]}) ? " checked" : "" %>' if val else ""
                options_html.append(f'<label class="option"><input type="radio"{radio} value="{esc(option, quote=True)}"{checked}> {esc(option)}</label>')
            return f'<fieldset><legend>{name}</legend>{"".join(options_html)}</fieldset>'
        if kind == "checkbox":
            checked = f'<%= Boolean.TRUE.equals({val[0]}) ? " checked" : "" %>' if val else ""
            return f'<label class="option"><input type="checkbox"{attr} value="true"{checked}> {name}</label>'
        if kind in {"label", "output"}:
            return esc(options[min(row or 0, len(options) - 1)]) if options else ""
        if kind == "remove":
            return '<button class="button secondary" type="button" data-ui="remove" aria-label="Quitar fila">X</button>'
        if kind == "select":
            select = []
            for option in options:
                value = "" if option.startswith("[") or (prop.startswith("id") and not option.isdecimal()) else option
                selected = (f'<%= "{jstr(value)}".equals(String.valueOf({val[0]})) ? " selected" : "" %>'
                            if val and value else "")
                select.append(f'<option value="{esc(value, quote=True)}"{selected}>{esc(option)}</option>')
            if binding in CATALOGS:
                attribute, kind_bean, key, labels = CATALOGS[binding]
                self.counter += 1
                seq = self.counter
                item = f"opcion{seq}"
                label_args = ", ".join(getter(item, p) for p in labels.split("+"))
                value_expr = getter(item, key)
                selected = f'<%= java.util.Objects.equals({val[0]}, {value_expr}) ? " selected" : "" %>' if val else ""
                select.append(f'<% Object opciones{seq} = request.getAttribute("{attribute}"); if (opciones{seq} instanceof List<?>) {{ '
                              f'for (Object fila : (List<?>) opciones{seq}) {{ {fq(kind_bean)} {item} = dato(fila, {fq(kind_bean)}.class); if ({item} != null) {{ %>'
                              f'<option value="<%= seguro({value_expr}) %>"{selected}><%= mostrar("", {label_args}) %></option><% }} }} }} else {{ %>')
            if val and prop.startswith("id"):
                select.append(f'<% if ({val[0]} != null && !Integer.valueOf(0).equals({val[0]})) {{ %><option value="{expr}" selected>{expr}</option><% }} %>')
            if binding in CATALOGS:
                select.append('<% } %>')
            widget = f'<select{attr}{aria}>{"".join(select)}</select>'
        elif kind == "textarea":
            prompt = f' placeholder="{esc(options[0], quote=True)}"' if options else ""
            widget = f'<textarea{attr}{aria}{prompt}>{expr}</textarea>'
        else:
            input_type = "number" if kind == "decimal" else kind
            extra = ' step="0.01"' if kind == "decimal" else ""
            if kind == "file":
                extra = ' accept=".pdf,.png,.jpg,.jpeg,.dcm"'
            elif expr:
                extra += f' value="{expr}"'
            if options and kind in {"text", "number", "decimal"}:
                extra += f' placeholder="{esc(options[0], quote=True)}"'
            widget = f'<input type="{input_type}"{attr}{aria}{extra}>'
        return widget if kind == "hidden" else f'<label class="field">{f"<span>{name}</span>" if name else ""}{widget}</label>'

    def table(self, headers, bean, attribute, columns, examples=""):
        labels = headers.split(";")
        props = columns.split(";")
        assert len(labels) == len(props), (self.screen.frame, headers, columns)
        self.counter += 1
        seq = self.counter
        def button(prop, identifier=None):
            label, _, destination = prop[1:].partition(">")
            if not destination:
                return f'<button class="button secondary" type="button" disabled>{esc(label)}</button>'
            href = url(destination) + (f'?idEspecialistaDestino=<%= {identifier} %>' if identifier else "")
            return f'<a class="button secondary" href="{href}">{esc(label)}</a>'

        static = []
        if examples:
            for row in examples.split(" // " if " // " in examples else " / "):
                values = row.split(";")
                assert len(values) == len(props), (self.screen.frame, row, props)
                static.append('<tr class="example">' + "".join(
                    f"<td>{button(p) if p.startswith('!') else esc(v)}</td>"
                    for p, v in zip(props, values)) + "</tr>")
        rows = "".join(static)
        if bean != "-":
            cells = []
            for prop in props:
                if prop.startswith("!"):
                    cells.append(button(prop, "item.getIdPersonalMedico()" if bean == "EspecialistaBean" else None))
                elif prop.startswith("@"):
                    # Cross-Bean names are joined by ID through a request map when supplied.
                    related, fields = properties(prop[1:])
                    if bean == "CitaBean" and related == "PacienteBean":
                        key, mapping = "item.getIdPaciente()", "pacientesPorId"
                    elif bean == "RequerimientoBean" and related == "InsumoBean":
                        key, mapping = "item.getIdInsumo()", "insumosPorId"
                    else:
                        raise ValueError(prop)
                    related_item = f"asociado{seq}"
                    cells.append(f'<% {fq(related)} {related_item} = dato(asociado(request.getAttribute("{mapping}"), {key}), {fq(related)}.class); %>'
                                 + f'<%= {related_item} == null ? "" : mostrar("", '
                                 + ", ".join(getter(related_item, p) for p in fields) + ") %>")
                elif prop == "-":
                    cells.append("")
                else:
                    cells.append('<%= mostrar("", ' + ", ".join(getter("item", p) for p in prop.split("+")) + ") %>")
            rows = (f'<% Object filas{seq} = request.getAttribute("{attribute}"); if (filas{seq} instanceof List<?>) {{ '
                    f'for (Object fila{seq} : (List<?>) filas{seq}) {{ {fq(bean)} item = dato(fila{seq}, {fq(bean)}.class); if (item != null) {{ %>'
                    + "<tr>" + "".join(f"<td>{cell}</td>" for cell in cells) + "</tr>"
                    + "<% } } } else { %>" + rows + "<% } %>")
        return self.wrap_table(labels, rows)

    @staticmethod
    def wrap_table(headers, rows, editable=False):
        header = "".join(f'<th scope="col">{esc(v)}</th>' for v in headers)
        return (f'<div class="table-wrap"><table><thead><tr>{header}</tr></thead>'
                f'<tbody{" data-editable" if editable else ""}>{rows}</tbody></table></div>')

    def edit_table(self, headers, number, columns):
        labels = headers.split(";")
        definitions = [col.split(":", 2) for col in columns.split(";")]
        assert len(labels) == len(definitions)
        rows = []
        for i in range(int(number)):
            cells = []
            for label, (binding, kind, options) in zip(labels, definitions):
                options = options.replace(",", ";")
                if kind == "select" and len(options.split(";")) > 1:
                    values = options.split(";")
                    selected = values[i % len(values)]
                    options = ";".join([selected] + [v for v in values if v != selected])
                cells.append(f"<td>{self.field(label, binding, kind, options, i)}</td>")
            rows.append("<tr>" + "".join(cells) + "</tr>")
        return self.wrap_table(labels, "".join(rows), True)

    def action(self, label, target, alternate="", method="post"):
        label = esc(label)
        if target.startswith("@"):
            if (self.screen.frame, target[1:]) in PREVIEWS:
                return self.action(label, PREVIEWS[self.screen.frame, target[1:]])
            return f'<a class="button secondary" href="{url(target[1:])}">{label}</a>'
        if target.startswith(("+", "!")):
            return f'<button type="button" class="button secondary" data-ui="{target[1:]}">{label}</button>'
        if target == "-":
            return f'<button type="button" class="button" disabled>{label}</button>'
        route = self.routes[alternate or self.screen.servlet][0]
        location = f"{CTX}{route}"
        return (f'<button type="submit" class="button" name="_accion" value="{target}" '
                f'formaction="{location}" formmethod="{method}">{label}</button>')

    def teeth(self, labels):
        cells = [v for v in self.children if v["_type"] == "WFInputView"
                 and 23 <= v.get("width", 0) <= 25 and 23 <= v.get("height", 0) <= 26]
        y_counts = defaultdict(list)
        for v in cells:
            y_counts[round(v["top"] / 8)].append(v)
        groups = sorted((g for g in y_counts.values() if len(g) >= 14), key=lambda g: g[0]["top"])
        if len(groups) != 2:
            raise ValueError((self.screen.frame, [len(g) for g in y_counts.values()]))
        sizes = [len(g) for g in groups]
        start = 8 if sizes[0] == 16 else 7
        codes = [list(range(10 + start, 10, -1)) + list(range(21, 21 + start)),
                 list(range(40 + start, 40, -1)) + list(range(31, 31 + start))]
        rows = []
        for i, group in enumerate(groups):
            if labels:
                rows.append(f"<span>{esc(labels.split(';')[i])}</span>")
            rows.extend(f'<button type="button" class="tooth" data-ui="tooth" aria-label="Pieza {code}" aria-pressed="false" value="{code}"></button>'
                        for code in codes[i][:sizes[i]])
        return '<div class="teeth-wrap"><div class="teeth">' + "".join(rows) + "</div></div>"

    def tabs(self, labels):
        links, panels = [], []
        for i, label in enumerate(labels.split(";")):
            links.append(f'<button type="button" role="tab" id="pestana-{i}" aria-controls="panel-{i}" aria-selected="{str(i == 0).lower()}" data-ui="tab">{esc(label)}</button>')
            fields = {
                "Filiación": ("HistoriaClinicaBean.nombrePaciente+dniPaciente",),
                "Planes": ("PlanTratamientoBean.codigoPlan+estadoPlan",),
                "Notas": ("SesionClinicaBean.evolucionClinica",),
                "Estudios": ("EstudioRadiograficoBean.nombreArchivo",),
                "Odontograma": ("OdontogramaBean.hallazgosDentales",),
            }.get(label, ())
            content = " ".join('<%= mostrar("", ' + ", ".join(self.value(field)) + ") %>" for field in fields)
            panels.append(f'<div role="tabpanel" id="panel-{i}" aria-labelledby="pestana-{i}"{"" if i == 0 else " hidden"}>{content}</div>')
        return '<div><div class="tabs" role="tablist">' + "".join(links) + "</div>" + "".join(panels) + "</div>"

    def render(self):
        s = self.screen
        route = self.routes[s.servlet][0]
        flag = s.file + (f"~{s.state}" if s.state else "")
        output = [f'<h1>{esc(s.title)}</h1>',
                  '<% if (request.getAttribute("mensajeVista") != null) { %>'
                  '<p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>',
                  f'<form class="stack" method="post" action="{CTX}{route}"'
                  + (' enctype="multipart/form-data"' if any(k == "F" and a[2] == "file" for k, a in s.controls) else "") + '>',
                  f'<input type="hidden" name="_pantalla" value="{flag}">']
        actions = []
        for kind, args in s.controls:
            if kind == "B":
                actions.append(self.action(*args))
                continue
            if actions:
                output.append('<div class="actions">' + "".join(actions) + "</div>")
                actions = []
            if kind == "F":
                output.append(self.field(*args))
            elif kind == "O":
                label, binding, fallback = args
                values = self.value(binding)
                value = '<%= mostrar("' + jstr(fallback) + '", ' + ", ".join(values) + ") %>" if values else esc(fallback)
                output.append(f'<p class="readout">{f"<strong>{esc(label)}:</strong> " if label else ""}{value}</p>')
            elif kind == "T":
                output.append(self.table(*args))
            elif kind == "E":
                output.append(self.edit_table(*args))
            elif kind == "G":
                if s.frame in {"3.4", "6.2"}:
                    output.append(self.field("Pieza", "SesionClinicaBean.piezaDental", "hidden"))
                output.append(self.teeth(args[0]))
                if s.frame == "3.1":
                    output.append(self.action("+", "+odontograma"))
            elif kind == "K":
                output.append(self.field("", args[0], "radio", args[1]))
            elif kind == "N":
                output.append(self.tabs(args[0]))
            elif kind == "H":
                output.append(f"<h2>{esc(args[0])}</h2>")
            elif kind == "S":
                output.append(f'<% if (request.getAttribute("mensajeVista") == null) {{ %><p class="status example">{esc(args[0])}</p><% }} %>')
            elif kind == "X":
                output.append(f'<p class="note">{esc(args[0])}</p>')
            elif kind == "I":
                output.append(f'<img width="32" height="24" src="{CTX}/assets/prototipo-derivacion.png" alt="Datos de contacto omitidos">')
        if actions:
            output.append('<div class="actions">' + "".join(actions) + "</div>")
        output.append("</form>")
        variables = "\n".join(f'{fq(bean)} b_{item_attr(bean)} = dato(request.getAttribute("{item_attr(bean)}"), {fq(bean)}.class);'
                              for bean in sorted(self.beans))
        return "<%\n" + variables + "\n%>\n" + "\n".join(output)


def write_transport(data, frames, routes):
    beans, _ = java_symbols()
    rows = ["# servlet\tpantalla\taccion\tmetodo\tcampos\tdestino"]
    for screen in data:
        view = View(screen, frames, routes)
        view.render()
        fields = ",".join(
            f"{bean}:{prop}:{beans[bean][prop]}:{kind}" for bean, prop, kind in dict.fromkeys(view.fields)
        )
        key = screen.file + (f"~{screen.state}" if screen.state else "")
        for kind, args in screen.controls:
            if kind != "B":
                continue
            action = args[1]
            destination = ""
            if action.startswith("@") and (screen.frame, action[1:]) in PREVIEWS:
                destination = action[1:].replace("#", "~")
                action = PREVIEWS[screen.frame, action[1:]]
            if action not in {"-"} and not action.startswith(("@", "+", "!")):
                name = (args[2] if len(args) > 2 and args[2] else screen.servlet) + "Servlet"
                method = args[3] if len(args) > 3 else "post"
                rows.append("\t".join((name, key, action, method.upper(), fields, destination)))
    save(ROOT / "src/main/resources/pe/com/smylive/web/vistas.tsv", "\n".join(dict.fromkeys(rows)) + "\n")


def jstr(string):
    return string.replace("\\", "\\\\").replace('"', '\\"').replace("\n", "\\n")


def document(title, contents):
    prefix = CTX
    return f"""<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>{title} · Smylive</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Fredoka:wght@500;600;700&amp;family=Plus+Jakarta+Sans:wght@400;500;600;700;800&amp;display=swap" rel="stylesheet">
    <link rel="stylesheet" href="{prefix}/assets/smylive.css">
    <link rel="stylesheet" href="{prefix}/assets/portal.css">
    <script defer src="{prefix}/assets/smylive.js"></script>
    <script defer src="{prefix}/assets/portal.js"></script>
</head>
<body>
    <%@ include file="/WEB-INF/vistas/portal.jspf" %>
{contents}
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
"""


def write_views(mdj):
    data = screens()
    frames = wireframes(mdj)
    image = next(view for view in frames["1.3"][2] if view["_type"] == "ImageView")
    (WEB / "assets/prototipo-derivacion.png").write_bytes(base64.b64decode(image["imageData"].split(",", 1)[1]))
    _, routes = java_symbols()
    by_file = defaultdict(list)
    by_frame = {screen.frame: screen for screen in data}
    save(WEB / "WEB-INF/vistas/portal-datos.jspf", navigation_data(data))
    for screen in data:
        by_file[screen.file].append(screen)
    for file, states in by_file.items():
        if not any(not s.state for s in states):
            default = states[0]
        else:
            default = next(s for s in states if not s.state)
        fallback = esc(default.title)
        directive = ('<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>\n'
                     '<%@ include file="/WEB-INF/vistas/comun.jspf" %>\n')
        sections = []
        if len(states) > 1:
            directive += '<% String estadoVista = (String) request.getAttribute("estadoVista"); if (estadoVista == null) estadoVista = request.getParameter("vista"); %>\n'
        directive += frame_variable(states, default)
        for state in [s for s in states if s is not default] + [default]:
            contents = View(state, frames, routes).render()
            related = next_actions(state, by_frame, url)
            if related:
                contents += "\n" + related
            if len(states) == 1:
                sections.append(contents)
            elif state is default:
                sections.append(("<% } else { %>\n" if sections else "") + contents + "\n<% } %>")
            else:
                lead = "} else " if sections else ""
                sections.append(f'<% {lead}if ("{state.state}".equals(estadoVista)) {{ %>\n' + contents)
        save(WEB / (file + ".jsp"), directive + document(fallback, '<article class="screen">\n' + "\n".join(sections) + '\n</article>'))
    for file, target in {
        "cancelarCita": "reprogramarCita", "generarOrdenAdelanto": "registrarAceptacionPlan",
    }.items():
        save(WEB / (file + ".jsp"),
             '<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>\n'
             f'<% response.sendRedirect(response.encodeRedirectURL(request.getContextPath() + "/{target}.jsp")); %>\n')
    for filename, title, fragment in (
        ("menu", "Resumen clínico", "dashboard"), ("consultaPortal", "Buscar paciente", "consulta-portal"),
    ):
        save(WEB / (filename + ".jsp"), '<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>\n'
             '<% String marcoPortal = "inicio"; %>\n'
             + document(title, f'<%@ include file="/WEB-INF/vistas/{fragment}.jspf" %>'))
    write_transport(data, frames, routes)


if __name__ == "__main__":
    write_views(Path(sys.argv[1]))
