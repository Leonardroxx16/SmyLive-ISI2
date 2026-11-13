"""Genera la matriz de cruce antes de materializar las vistas."""
from pathlib import Path
from dataclasses import dataclass
from hashlib import sha256
import json
import re
import sys

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[1]
PREVIEWS = {
    ("1.1", "consultarEspecialistas"): "doPost",
    ("3.3", "consultarPresupuesto"): "registrarPlanTratamiento",
    ("6.2", "adjuntarEstudioRadiografico#historia"): "doPost",
    ("7.2", "registrarCita#confirmacion"): "agendarCita",
    ("8.5", "modificarHorario#confirmacion"): "modificarHorario",
}


@dataclass
class Screen:
    frame: str
    file: str
    state: str
    servlet: str
    title: str
    controls: list


def screens():
    result = []
    for line in (HERE / "pantallas.txt").read_text(encoding="utf-8").splitlines():
        if line.startswith("@"):
            result.append(Screen(*line[1:].split("|"), []))
        elif line and not line.startswith("#"):
            kind, fields = line.split(" ", 1) if " " in line else (line, "")
            result[-1].controls.append((kind, fields.split("|")))
    return result


def elements(node):
    if isinstance(node, dict):
        yield node
        for child in node.values():
            yield from elements(child)
    elif isinstance(node, list):
        for child in node:
            yield from elements(child)


def wireframes(mdj):
    items = {obj["_id"]: obj for obj in elements(json.loads(mdj.read_bytes())) if "_id" in obj}
    result = {}
    diagrams = [x for x in items.values() if x.get("_type") == "WFWireframeDiagram"]
    for group, diagram in enumerate(diagrams, 1):
        frames = [v for v in diagram["ownedViews"] if v["_type"] == "WFWebFrameView"]
        for frame in frames:
            number = items[frame["model"]["$ref"]]["name"].removeprefix("WebFrame")
            children = []
            for v in diagram["ownedViews"]:
                if v in frames:
                    continue
                x = v.get("left", 0) + v.get("width", 0) / 2
                y = v.get("top", 0) + v.get("height", 0) / 2
                inside = (frame["left"] - 4 <= x <= frame["left"] + frame["width"] + 4
                          and frame["top"] - 4 <= y <= frame["top"] + frame["height"] + 4)
                parent = v.get("containerView", {}).get("$ref")
                if parent == frame["_id"] or (parent not in {f["_id"] for f in frames} and inside):
                    children.append(v)
            strings = [v["text"].strip() for v in sorted(children, key=lambda o: (o.get("top", 0), o.get("left", 0)))
                       if v.get("text", "").strip()]
            result[f"{group}.{number}"] = (diagram["name"].strip(), frame, children, strings)
    return result


def java_symbols():
    base = ROOT / "src/main/java/pe/com/smylive"
    beans = {}
    for file in (base / "bean").rglob("*.java"):
        name = ".".join(file.relative_to(base / "bean").with_suffix("").parts)
        source = file.read_text(encoding="utf-8")
        fields = re.findall(r"^    private ([\w.<>]+) (\w+)\s*;", source, re.M)
        beans[name] = {identifier: kind for kind, identifier in fields}
    servlets = {}
    for file in (base / "controller").glob("*Servlet.java"):
        source = file.read_text(encoding="utf-8")
        route = re.search(r'@WebServlet\("(/\w+)"\)', source)[1]
        servlets[file.stem.removesuffix("Servlet")] = (
            route, set(re.findall(r"^    (?:public|protected) \w+ (\w+)\(", source, re.M)))
    return beans, servlets


def properties(binding):
    if binding == "-":
        return None, []
    bean, props = binding.rsplit(".", 1)
    return bean, props.split("+")


def validate_binding(binding, beans):
    bean, props = properties(binding)
    for prop in props:
        if prop not in beans[bean]:
            raise ValueError(f"{binding} carece de propiedad Java {prop}")


def build_matrix(mdj, data, frames, beans, servlets):
    assert len(data) == len(frames) and {s.frame for s in data} == set(frames)
    lines = [
        "# Smylive · Matriz de prototipos, vistas y controladores", "",
        f"SHA-256 del MDJ: `{sha256(mdj.read_bytes()).hexdigest()}`.", "",
        "Los nombres de pantalla proceden de los 43 marcos de los ocho diagramas de prototipos. "
        "La matriz indica el estado de cada vista compartida. El sufijo de estado se usa para navegar "
        "dentro de la misma JSP. «Sin atributo» conserva el control visual fuera del contrato del Bean. "
        "Las rutas anotadas existían en Java. Sus métodos HTTP respondían 501 y las acciones de negocio "
        "carecían de implementación operativa.", "",
        "## Navegación",
        "",
        "`index.jsp` → **Ingresar al Sistema** (ES) / **Enter the System** (EN) → `menu.jsp` (Resumen clínico) "
        "→ módulo en el sidebar → pestaña o paso. El cajón **Inspector** reúne los 43 estados del modelo. "
        "El selector de rol prioriza módulos en la sesión del navegador. Los indicadores, el buscador rápido "
        "y los avisos del portal usan datos de demostración.",
        "",
        "| Módulo en el menú | Pantallas accesibles |",
        "|---|---:|",
        *(f"| {module} | {sum(frames[s.frame][0] == module for s in data)} |"
          for module in dict.fromkeys(frames[s.frame][0] for s in data)),
        "",
        "## Prototipo, vista, Bean y controlador",
        "",
        "Cada fila es accesible desde el flujo de su módulo y el cajón Inspector. Agenda y Citas reúne "
        "los dos grupos de citas. La variante se abre con `?vista=estado` en la JSP compartida.",
        "",
        "| Caso de uso / pantalla | JSP | Controles, campos y columnas → Bean | Controlador y acción |",
        "|---|---|---|---|",
    ]
    for s in data:
        module, frame, children, strings = frames[s.frame]
        assert s.title in strings, (s.frame, s.title, strings)
        mapped = []
        actions = []
        for kind, args in s.controls:
            label = args[0]
            if kind in {"F", "O", "K"}:
                binding = label if kind == "K" else args[1]
                validate_binding(binding, beans)
                title = "Bloques" if kind == "K" else label or "(campo sin etiqueta)"
                mapped.append(f"{title} → " + (f"`{binding}`" if binding != "-" else "sin atributo"))
            elif kind == "T":
                headers, bean, _, columns = args[:4]
                for i, (header, prop) in enumerate(zip(headers.split(";"), columns.split(";"))):
                    if prop.startswith("!"):
                        mapped.append(prop[1:].split(">")[0] + " (acción de fila)")
                    else:
                        binding = prop[1:] if prop.startswith("@") else f"{bean}.{prop}" if prop != "-" else "-"
                        validate_binding(binding, beans)
                        mapped.append(f"{header or f'Columna {i + 1}'} → " + (f"`{binding}`" if binding != "-" else "sin atributo"))
            elif kind == "E":
                for header, col in zip(label.split(";"), args[2].split(";")):
                    binding = col.split(":")[0]
                    validate_binding(binding, beans)
                    mapped.append(f"{header or 'Acción de fila'} → " + (f"`{binding}`" if binding != "-" else "sin atributo"))
            elif kind == "G":
                mapped.append("Odontograma (dos arcadas); casillas → " +
                              ("`DetallePlanTratamientoBean.piezaDental`" if s.frame == "3.1" else "`SesionClinicaBean.piezaDental`"))
            elif kind == "N":
                mapped.append("Pestañas " + label.replace(";", ", "))
            elif kind == "B":
                action = args[1]
                if action.startswith("@"):
                    preview = PREVIEWS.get((s.frame, action[1:]))
                    if preview:
                        route, methods = servlets[s.servlet]
                        assert preview in methods
                        actions.append(f"{label} → `{route}.{preview}` → `{action[1:]}` (vista previa)")
                    else:
                        actions.append(f"{label} → `{action[1:]}`")
                elif action.startswith(("+", "!")):
                    actions.append(f"{label} (acción de interfaz)")
                elif action == "-":
                    actions.append(f"{label} (sin método web en el modelo)")
                else:
                    controller = args[2] if len(args) > 2 and args[2] else s.servlet
                    route, methods = servlets[controller]
                    assert action in methods, (route, action)
                    actions.append(f"{label} → `{route}.{action}`")
        view = f"`{s.file}.jsp" + (f"?vista={s.state}" if s.state else "") + "`"
        primary = servlets[s.servlet][0]
        lines.append(f"| {module} · {s.title} <br> Marco {s.frame} | {view} | "
                     + "<br>".join(mapped) + f" | `{primary}`"
                     + ("<br>" + "<br>".join(actions) if actions else "") + " |")
    lines += ["", "## Restricciones de enlace", "",
              "- Los nombres de Bean se conservan en los controles enlazados. Las filas repetidas usan el mismo "
              "nombre de parámetro y un solo ID por documento. Los demás controles están asociados a sus etiquetas "
              "sin duplicar IDs.",
              "- Los datos de ejemplo provienen del prototipo. Los datos que entregue Java se presentan con getters "
              "de los Beans y se escapan al renderizar. Las columnas sin propiedad son datos de referencia visual.",
              "- Los botones de navegación enlazan vistas compartidas y las operaciones de envío usan las rutas "
              "del proyecto. Las confirmaciones muestran el estado de la petición. El modelo no define SQL, APIs POS, "
              "mensajería ni carga persistente de adjuntos.", "",
              "- Los estados de ejemplo son ilustrativos. Las acciones del servidor con contrato parcial devuelven HTTP 501 "
              "y un aviso dentro de la JSP. Cinco acciones de continuación preparan una vista previa mediante HTTP 200.", "",
              "## Texto original por marco", ""]
    for s in data:
        module, frame, _, strings = frames[s.frame]
        lines += [f"### {s.frame} · {s.title}", "", f"Vista StarUML `{frame['_id']}` en {module}.", "",
                  *("- " + item.replace("\n", " / ") for item in strings), ""]
    return "\n".join(lines)


if __name__ == "__main__":
    source = Path(sys.argv[1])
    beans, servlets = java_symbols()
    matrix = build_matrix(source, screens(), wireframes(source), beans, servlets)
    (ROOT / "MATRIZ-VISTAS.md").write_text(matrix, encoding="utf-8")
