"""Materializa el diseño de Smylive como proyecto Java. Requiere Python 3.10+."""

import argparse
from collections import defaultdict, deque
from dataclasses import dataclass, field
from hashlib import sha256
from html import escape
import json
from pathlib import Path
import re


ROOT = Path(__file__).resolve().parents[1]
PACKAGE = "pe.com.smylive"
LAYERS = {"Beans": "bean", "DAO": "dao", "Clases": "service", "Interfaces": "service",
          "Controlador": "controller", "Vista": "view", "Util": "util"}
ACTOR_CLASSES = {"AS_Recepcionista", "AS_Asistente_Dental", "AS_Odontologa", "AS_EspecialistaExterno", "POS"}
LIBRARY = {
    "ArrayList": "java.util.ArrayList", "List": "java.util.List", "Date": "java.util.Date",
    "Connection": "java.sql.Connection", "Time": "java.sql.Time",
    "HttpServletRequest": "jakarta.servlet.http.HttpServletRequest",
    "HttpServletResponse": "jakarta.servlet.http.HttpServletResponse",
    "JDateChooser": "com.toedter.calendar.JDateChooser",
    **{name: f"javax.swing.{name}" for name in ("JTextField", "JComboBox", "JLabel", "JTable")},
}
BUILTINS = {"void", "int", "long", "double", "boolean", "String", "Object"}
DEPENDENCIES = {
    "EvaluacionEspecialistaServlet": {"registrarEvaluacion": "evaluacionService.registrarEvaluacion",
                                     "consultarEvaluacionPorDerivacion": "evaluacionService.consultarEvaluacionPorDerivacion"},
    "EvaluacionEspecialistaServiceImp": {"registrarEvaluacion": "evaluacionDAO.registrarEvaluacion",
                                        "consultarEvaluacionPorDerivacion": "evaluacionDAO.buscarEvaluacionPorDerivacion"},
    "EspecialistaServiceImp": {"consultarEspecialistasAutorizados": "especialistaDAO.listarEspecialistasAutorizados",
                               "filtrarPorEspecialidad": "especialistaDAO.buscarPorEspecialidad",
                               "obtenerEspecialistaPorId": "especialistaDAO.buscarPorId"},
    "DerivacionServiceImp": {"derivarAEspecialista": "derivacionDAO.registrarDerivacion",
                           "consultarDerivacionesPaciente": "derivacionDAO.listarDerivacionesPorPaciente",
                           "consultarDerivacion": "derivacionDAO.buscarDerivacionPorId",
                           "cambiarEstadoDerivacion": "derivacionDAO.actualizarEstadoDerivacion"},
    "EstudioRadiograficoServiceImp": {"adjuntarEstudioRadiografico": "estudioDAO.registrarEstudio",
                                    "consultarEstudiosPorHistoria": "estudioDAO.listarEstudiosPorHistoria",
                                    "consultarEstudio": "estudioDAO.buscarEstudioPorId"},
    "CitaServiceImp": {"consultarCitaPorId": "citaDAO.obtenerCitaPorId",
                       "consultarCitasPorPaciente": "citaDAO.listarCitasPorPaciente",
                       "consultarCitasPorFechaYSede": "citaDAO.listarCitasPorFechaYSede",
                       "listarCitasAfectadas": "citaDAO.listarPorHorario"},
    "PacienteServiceImp": {"buscarPacientePorDni": "pacienteDAO.buscarPorDni",
                           "buscarPacientesPorNombres": "pacienteDAO.buscarPorNombres",
                           "validarPaciente": "pacienteDAO.buscarPacientePorDni"},
    "InsumoServiceImp": {"consultarStockInsumo": "insumoDAO.buscarInsumoPorId",
                         "consultarReporteStockCritico": "insumoDAO.listarInsumosStockCriticoPorSede"},
    "HorarioServiceImp": {"consultarCalendarioDisponibilidad": "horarioDAO.listarHorariosDisponibles",
                          "listarAgenda": "horarioDAO.listarPorProfesional"},
    "HistoriaClinicaServiceImp": {"consultarHistoriaClinica": "historiaClinicaDAO.buscarHistoriaPorId",
                                 "obtenerFichaClinica": "historiaClinicaDAO.buscarHistoriaPorId"},
}


def name(obj):
    return obj.get("name", "")


def ref(obj, key):
    return obj.get(key, {}).get("$ref")


def named_refs(value):
    if isinstance(value, dict):
        if "_id" in value:
            yield value
        for v in value.values():
            yield from named_refs(v)
    elif isinstance(value, list):
        for v in value:
            yield from named_refs(v)


def scope(index, obj):
    names = []
    while parent := ref(obj, "_parent"):
        obj = index[parent]
        names.append(name(obj).strip())
    return tuple(reversed(names))


@dataclass(frozen=True)
class Operation:
    name: str
    params: tuple
    result: str | None
    visibility: str

    @property
    def key(self):
        return self.name, tuple(re.sub(r"<[^>]+>", "", t) for _, t in self.params)

    def declaration(self):
        return f"{self.result or ''} {self.name}({', '.join(f'{t} {n}' for n, t in self.params)})".strip()


@dataclass
class Classifier:
    name: str
    package: str
    interface: bool
    members: dict = field(default_factory=dict)
    operations: dict = field(default_factory=dict)
    ids: list = field(default_factory=list)
    diagrams: set = field(default_factory=set)
    actors: dict = field(default_factory=lambda: defaultdict(set))
    links: set = field(default_factory=set)
    interfaces: set = field(default_factory=set)
    imports: set = field(default_factory=set)
    omitted_interfaces: set = field(default_factory=set)
    parent: str = ""
    extra: str = ""

    @property
    def qualified(self):
        return f"{self.package}.{self.name}"


def declaration(index, element, context):
    raw = element.get("type", "")
    raw = name(index[raw["$ref"]]) if isinstance(raw, dict) else raw
    identifier = name(element)
    if raw.endswith(":"):
        identifier, raw = raw[:-1].strip(), identifier
    raw = raw.removeprefix(":").strip()
    if match := re.fullmatch(r"(\w+)~(\w+)~", raw):
        raw = f"{match[1]}<{match[2]}>"
    if raw in {"¡EspecialistaDAO", "¡PacienteDAO"}:
        raw = "I" + raw[1:]
    if context[3] == "Gestion de horarios":
        raw = re.sub(r"\bHorarioBean\b", PACKAGE + ".bean.horarios.HorarioBean", raw)
    return identifier, raw


def parse_operation(index, obj, uml, context):
    op_name = name(uml)
    params = []
    returns = []
    for param in uml.get("parameters", []):
        identifier, java_type = declaration(index, param, context)
        if param.get("direction") == "return":
            returns.append(java_type)
        else:
            params.append((identifier, java_type))
    if op_name == "setNumeroSesionesEstimadas(numeroSesionesEstimadas: int): void":
        op_name = "setNumeroSesionesEstimadas"
        params = [("numeroSesionesEstimadas", "int")]
        returns = ["void"]
    if len(returns) > 1:
        raise ValueError(f"Varios retornos en {name(obj)}.{op_name}")
    result = returns[0] if returns else (None if op_name == name(obj) else "void")
    return Operation(op_name, tuple(params), result, uml.get("visibility", "public"))


def package_for(obj, context):
    layer = LAYERS[context[-1]]
    if name(obj) == "HorarioBean" and context[3] == "Gestion de horarios":
        return PACKAGE + ".bean.horarios"
    if layer == "view" and name(obj).startswith("Frm"):
        return PACKAGE + ".view.escritorio"
    return PACKAGE + "." + layer


def add_field(cls, identifier, java_type, visibility, decisions):
    previous = cls.members.get(identifier)
    if previous and previous != (java_type, visibility):
        alternatives = {previous[0], java_type}
        if alternatives not in ({"ICitaDAO", "CitaDAO"}, {"IPacienteDAO", "PacienteDAO"}):
            raise ValueError(f"Conflicto de atributo en {cls.name}.{identifier}: {alternatives}")
        java_type = next(t for t in alternatives if t.startswith("I"))
        decisions.add(f"`{cls.name}.{identifier}` reúne `{' / '.join(sorted(alternatives))}` bajo `{java_type}`. "
                      "El DAO concreto implementa ese contrato.")
    cls.members[identifier] = (java_type, visibility)


def add_operation(cls, op, decisions):
    old = cls.operations.get(op.key)
    if not old:
        cls.operations[op.key] = op
        return
    if old == op:
        return
    if old.result != op.result:
        returns = {old.result, op.result}
        if returns == {"ArrayList<CitaBean>", "List<CitaBean>"}:
            cls.operations[op.key] = next(x for x in (old, op) if x.result.startswith("ArrayList"))
        else:
            raise ValueError(f"Colisión de retorno en {cls.name}: {old} y {op}")
    if old.result != op.result or old.params != op.params:
        chosen = cls.operations[op.key]
        decisions.add(f"`{cls.name}` conserva `{chosen.declaration()}` para las variantes "
                      f"`{old.declaration()}` y `{op.declaration()}`.")


def put_link(cls, diagram, relation, source, target, detail):
    cls.links.add((diagram, relation["_type"], source, target, detail, relation["_id"]))


def relation_data(index, view):
    relation = index[ref(view, "model")]
    if relation["_type"] == "UMLAssociation":
        tail, head = relation["end1"], relation["end2"]
        return relation, ref(tail, "reference"), ref(head, "reference"), tail, head
    return relation, ref(relation, "source"), ref(relation, "target"), {}, {}


def relation_details(tail, head):
    result = []
    for end in (tail, head):
        result.append(" ".join(f"{k}={end[k]}" for k in ("name", "multiplicity", "aggregation", "navigable") if end.get(k)))
    return " | ".join(result) if any(result) else ""


def process_diagram(index, classes, diagram, decisions):
    label = f"{scope(index, diagram)[3]} / {name(diagram)}"
    views = {v["_id"]: v for v in diagram.get("ownedViews", [])}
    present = {ref(v, "model") for v in views.values()
               if v["_type"] in {"UMLClassView", "UMLInterfaceView"}}
    adjacent = defaultdict(set)
    direct = defaultdict(set)
    for identifier in present & classes.keys():
        classes[identifier].diagrams.add((label, diagram["_id"]))
    for view in views.values():
        if not ref(view, "tail") or not ref(view, "head"):
            continue
        tail_view, head_view = (views.get(ref(view, k), {}) for k in ("tail", "head"))
        if not ref(tail_view, "model") or not ref(head_view, "model"):
            continue
        tail_id, head_id = ref(tail_view, "model"), ref(head_view, "model")
        tail_model, head_model = index[tail_id], index[head_id]
        relation, source_id, target_id, tail, head = relation_data(index, view)
        if not source_id or not target_id:
            continue
        source, target = classes.get(source_id), classes.get(target_id)
        source_name, target_name = name(index[source_id]), name(index[target_id])
        details = relation_details(tail, head)
        for cls in (source, target):
            if cls:
                put_link(cls, label, relation, source_name, target_name, details)
        if source and target:
            if relation["_type"] in {"UMLInterfaceRealization", "UMLGeneralization", "UMLRealization"}:
                if target.interface:
                    source.interfaces.add(target.qualified)
                elif relation["_type"] == "UMLGeneralization":
                    source.parent = target.qualified
            if relation["_type"] == "UMLAssociation":
                for origin, other, end in ((source, target, head), (target, source, tail)):
                    if name(end):
                        value_type = other.qualified
                        if "*" in end.get("multiplicity", ""):
                            value_type = f"List<{value_type}>"
                        add_field(origin, name(end), value_type, "private", decisions)
            if source.package.startswith(PACKAGE + ".view") and target.package.startswith(PACKAGE + ".view"):
                adjacent[source_id].add(target_id)
                adjacent[target_id].add(source_id)
        for a, b in ((tail_model, head_model), (head_model, tail_model)):
            if a["_type"] == "UMLActor" and b["_id"] in present:
                direct[b["_id"]].add(name(a))
        if tail_id in classes and head_id in classes:
            adjacent[tail_id].add(head_id)
            adjacent[head_id].add(tail_id)

    for start, actors in direct.items():
        pending = deque([start])
        visited = set()
        while pending:
            identifier = pending.popleft()
            if identifier in visited:
                continue
            visited.add(identifier)
            cls = classes[identifier]
            cls.actors[label].update((actor, "directa" if start == identifier else f"vía {classes[start].name}")
                                     for actor in actors)
            if cls.package.startswith(PACKAGE + ".controller"):
                continue
            pending.extend(i for i in adjacent[identifier]
                           if classes[i].package.startswith((PACKAGE + ".controller", PACKAGE + ".view")))


def derive(index, diagrams):
    decisions = set()
    classes = {}
    catalog = {}
    for diagram in diagrams:
        for view in diagram.get("ownedViews", []):
            if view["_type"] not in {"UMLClassView", "UMLInterfaceView"}:
                continue
            obj = index[ref(view, "model")]
            identifier, simple = obj["_id"], name(obj)
            if identifier in classes or simple in ACTOR_CLASSES:
                continue
            context = scope(index, obj)
            package = package_for(obj, context)
            key = f"{package}.{simple}"
            cls = catalog.setdefault(key, Classifier(simple, package, obj["_type"] == "UMLInterface"))
            cls.ids.append(identifier)
            classes[identifier] = cls
            for attribute in obj.get("attributes", []):
                member, java_type = declaration(index, attribute, context)
                add_field(cls, member, java_type, attribute.get("visibility", "public"), decisions)
            for operation in obj.get("operations", []):
                add_operation(cls, parse_operation(index, obj, operation, context), decisions)
    for diagram in diagrams:
        process_diagram(index, classes, diagram, decisions)
    complete_types(catalog, decisions)
    return catalog, decisions


def java_classes(catalog):
    return {q: c for q, c in catalog.items() if not c.name.endswith(".jsp") and c.name != "ArrayList"}


def simple_types(catalog):
    return {cls.name: q for q, cls in java_classes(catalog).items()
            if not q.startswith(PACKAGE + ".bean.horarios.")}


def complete_types(catalog, decisions):
    known = simple_types(catalog)
    missing = {java_type for cls in catalog.values() for java_type, _ in cls.members.values()
               if java_type.startswith("I") and java_type not in known}
    for simple in sorted(missing):
        impl = catalog[f"{PACKAGE}.dao.{simple[1:]}"]
        contract = Classifier(simple, impl.package, True)
        contract.extra = f"Contrato referenciado por tipo en el MDJ y derivado de {impl.name}."
        contract.operations.update({k: op for k, op in impl.operations.items() if op.result is not None})
        catalog[contract.qualified] = contract
        impl.interfaces.add(contract.qualified)
        decisions.add(f"`{simple}` existe como referencia de tipo. Se derivó su declaración de `{impl.name}`.")

    for cls in java_classes(catalog).values():
        for iface in tuple(cls.interfaces):
            methods = catalog[iface].operations
            conflicts = [f"`{cls.operations[k].declaration()}` / `{op.declaration()}`"
                         for k, op in methods.items() if k in cls.operations and cls.operations[k].result != op.result]
            if conflicts:
                cls.interfaces.remove(iface)
                cls.omitted_interfaces.add(iface)
                decisions.add(f"`{cls.name}` y `{catalog[iface].name}` conservan sus firmas sin "
                              "`implements` por retornos incompatibles. " + ", ".join(conflicts) + ".")
                continue
            for key, op in methods.items():
                if key not in cls.operations:
                    cls.operations[key] = op
        if cls.interface and cls.members:
            fields = ", ".join(f"`{t} {n}`" for n, (t, _) in cls.members.items())
            decisions.add(f"`{cls.name}` conserva como trazabilidad UML los atributos de instancia {fields}.")


def write(path, content):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(content, encoding="utf-8", newline="\n")


def type_in_source(cls, token, known):
    if token in BUILTINS:
        return token
    target = LIBRARY.get(token) or known.get(token) or (token if "." in token else None)
    if not target:
        raise ValueError(f"Tipo Java sin resolver: {cls.name} → {token}")
    short = target.rsplit(".", 1)[-1]
    if short == "HorarioBean":
        if target == cls.qualified:
            return short
        return target
    if target.rsplit(".", 1)[0] != cls.package:
        cls.imports.add(target)
    return short


def type_source(cls, value, known):
    return re.sub(r"[A-Za-z_]\w*(?:\.[A-Za-z_]\w*)*", lambda m: type_in_source(cls, m[0], known), value)


def getter_suffix(name):
    return name[0].upper() + name[1:]


def bean_operations(cls, ops):
    if not cls.package.startswith(PACKAGE + ".bean"):
        return
    keys = {op.key for op in ops}
    members = tuple((n, t) for n, (t, _) in cls.members.items())
    added = [Operation(cls.name, (), None, "public")]
    if members:
        added.append(Operation(cls.name, members, None, "public"))
    for name, java_type in members:
        added.extend((Operation("get" + getter_suffix(name), (), java_type, "public"),
                      Operation("set" + getter_suffix(name), ((name, java_type),), "void", "public")))
    for op in added:
        if op.key not in keys:
            ops.append(op)
            keys.add(op.key)


def concrete_dependency(cls, field_type, catalog):
    if field_type.startswith("I"):
        for q, candidate in catalog.items():
            if f"{candidate.package}.{field_type}" in candidate.interfaces:
                return q
        return None
    return simple_types(catalog).get(field_type)


def delegation(cls, op, catalog):
    overrides = DEPENDENCIES.get(cls.name, {})
    if cls.name == "EvaluacionEspecialistaServlet" and op.name in overrides:
        call = "new EvaluacionEspecialistaServiceImp()." + op.name
        cls.imports.add(PACKAGE + ".service.EvaluacionEspecialistaServiceImp")
        call_result = op.result
    else:
        target = overrides.get(op.name)
        if target:
            field_name, method = target.split(".")
            if field_name not in cls.members:
                return None
            candidates = [(field_name, method)]
        else:
            candidates = [(name, op.name) for name, (t, _) in cls.members.items() if t.endswith("DAO")]
        resolved = []
        for field_name, method in candidates:
            declared = cls.members[field_name][0]
            declared_cls = catalog.get(simple_types(catalog).get(declared))
            key = method, op.key[1]
            if declared_cls and key in declared_cls.operations:
                target_op = declared_cls.operations[key]
                if target_op.result == op.result or target or (
                        op.result.startswith("List<") and target_op.result == "Array" + op.result):
                    resolved.append((field_name + "." + method, target_op.result))
        if len(resolved) != 1:
            return None
        call, call_result = resolved[0]
    args = ", ".join(n for n, _ in op.params)
    expression = f"{call}({args})"
    if op.result == "void" and call_result == "boolean":
        return [f"if (!{expression}) {{", '    throw new IllegalStateException("La operación fue rechazada.");', "}"]
    if op.result == "void":
        return [expression + ";"]
    if op.result == call_result or (op.result.startswith("List<") and call_result == "Array" + op.result):
        return [f"return {expression};"]
    if op.result.startswith("ArrayList<") and call_result == op.result.removeprefix("Array"):
        cls.imports.add("java.util.ArrayList")
        return [f"return new ArrayList<>({expression});"]
    return None


def operation_body(cls, op, catalog):
    args = [n for n, _ in op.params]
    for n, (t, _) in cls.members.items():
        suffix = getter_suffix(n)
        if op.name in {"get" + suffix, "is" + suffix} and not args and op.result == t:
            return [f"return this.{n};"]
        if op.name == "set" + suffix and len(args) == 1 and op.params[0][1] == t and op.result == "void":
            return [f"this.{n} = {args[0]};"]
    if op.result is None:
        return [f"this.{n} = {n};" for n, t in op.params if n in cls.members and t == cls.members[n][0]]
    if cls.name == "ConexionBD" and op.name in {"getConnection", "getConexion"}:
        if op.name == "getConexion":
            return ["return getConnection();"]
        cls.imports.update({"javax.naming.InitialContext", "javax.naming.NamingException",
                            "javax.sql.DataSource", "java.sql.SQLException"})
        return ['try {', '    DataSource dataSource = InitialContext.doLookup("java:comp/env/jdbc/Smylive");',
                '    return dataSource.getConnection();',
                '} catch (NamingException | SQLException e) {',
                '    throw new IllegalStateException("No se pudo abrir el DataSource jdbc/Smylive.", e);', '}']
    if op.name == "calcularVuelto" and len(args) == 2:
        return [f"return {args[0]} - {args[1]};"]
    if op.name == "calcularTotal" and op.result == "double" and len(args) == 2:
        return [f"return {args[0]} + {args[1]};"]
    if cls.name == "PagoServiceImp" and op.name == "calcularTotalCobrado":
        return ["return lista.stream().mapToDouble(PagoBean::getMonto).sum();"]
    if cls.name == "ValidadorHorario" and op.name == "validarRango":
        return ["return inicio != null && fin != null && inicio.before(fin);"]
    if cls.name == "Validador" and op.name == "esMontoValido":
        return ["return Double.isFinite(monto) && monto > 0;"]
    delegated = delegation(cls, op, catalog)
    if delegated:
        return delegated
    return [f'throw new UnsupportedOperationException("El DCD no especifica la implementación de {cls.name}.{op.name}.");']


def javadoc(cls):
    lines = ["/**", f" * {escape(cls.name)}."]
    if cls.extra:
        lines.append(f" * <p>{escape(cls.extra)}</p>")
    if cls.diagrams:
        lines.extend((" * <p>Diagramas de diseño:</p>", " * <ul>"))
        for label, identifier in sorted(cls.diagrams):
            lines.append(f" * <li>{escape(label)} <code>{escape(identifier)}</code></li>")
        lines.append(" * </ul>")
    if cls.package.startswith((PACKAGE + ".controller", PACKAGE + ".view")):
        lines.append(" * <p>Actores por caso de uso:</p>")
        lines.append(" * <ul>")
        for label, _ in sorted(cls.diagrams):
            actors = sorted(cls.actors[label])
            text = "; ".join(f"{actor} ({via})" for actor, via in actors) or "Sin asociación de actor trazable a esta clase"
            lines.append(f" * <li>{escape(label)}. {escape(text)}.</li>")
        lines.append(" * </ul>")
    if cls.interface and cls.members:
        fields = ", ".join(f"{t} {n}" for n, (t, _) in cls.members.items())
        lines.append(f" * <p>Atributos UML de instancia: <code>{escape(fields)}</code>.</p>")
    if cls.omitted_interfaces:
        lines.append(f" * <p>Realizaciones UML con retornos incompatibles: {escape(', '.join(sorted(cls.omitted_interfaces)))}.</p>")
    lines.append(" */")
    return "\n".join(lines)


def java_source(cls, catalog, known):
    servlet = cls.name.endswith("Servlet") and cls.package == PACKAGE + ".controller"
    ops = list(cls.operations.values())
    bean_operations(cls, ops)
    if servlet:
        cls.imports.update({"jakarta.servlet.annotation.WebServlet", "jakarta.servlet.http.HttpServlet",
                            LIBRARY["HttpServletRequest"], LIBRARY["HttpServletResponse"], "java.io.IOException"})
    interface_keyword = " extends " if cls.interface else " implements "
    parent = cls.parent or ("jakarta.servlet.http.HttpServlet" if servlet else "")
    extends = " extends " + type_source(cls, parent, known) if parent else ""
    interfaces = interface_keyword + ", ".join(type_source(cls, x, known) for x in sorted(cls.interfaces)) if cls.interfaces else ""
    body = [f"public {'interface' if cls.interface else 'class'} {cls.name}{extends}{interfaces} {{"]
    if not cls.interface:
        for identifier, (t, visibility) in cls.members.items():
            source = type_source(cls, t, known)
            constructor = concrete_dependency(cls, t, catalog) if t.endswith("DAO") else None
            if constructor:
                suffix = f" = new {type_source(cls, constructor, known)}()"
            else:
                suffix = ""
            body.append(f"    {visibility} {source} {identifier}{suffix};")
    for op in ops:
        transport = servlet and op.name in {"doGet", "doPost"} and len(op.params) == 2
        override = transport or any(op.key in catalog[i].operations for i in cls.interfaces)
        visibility = "public" if servlet and op.result is None else op.visibility
        typ = f"{type_source(cls, op.result, known)} " if op.result else ""
        params = ", ".join(f"{type_source(cls, t, known)} {n}" for n, t in op.params)
        body.append("")
        if override:
            body.append("    @Override")
        decl = f"    {visibility} {typ}{op.name}({params})"
        if cls.interface:
            body.append(decl + ";")
        elif transport:
            body.extend((decl + " throws IOException {",
                         f'        {op.params[1][0]}.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED, "Flujo HTTP sin contrato en el DCD.");',
                         "    }"))
        else:
            lines = operation_body(cls, op, catalog)
            body.append(decl + " {")
            body.extend("        " + line for line in lines)
            body.append("    }")
    if servlet:
        for verb in ("doGet", "doPost"):
            if any(op.name == verb and len(op.params) == 2 for op in ops):
                continue
            body.extend(("", "    @Override",
                         f"    protected void {verb}(HttpServletRequest request, HttpServletResponse response) throws IOException {{",
                         '        response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED, "Flujo HTTP sin contrato en el DCD.");',
                         "    }"))
    body.append("}")
    imports = "".join(f"import {value};\n" for value in sorted(cls.imports))
    prefix = f'@WebServlet("/{cls.name}")\n' if servlet else ""
    return f"package {cls.package};\n\n" + (imports + "\n" if imports else "") + javadoc(cls) + "\n" + prefix + "\n".join(body) + "\n"


def web_page(title, content, jsp=False):
    directive = '<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>\n' if jsp else ""
    return directive + f"""<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>{escape(title)} · Smylive</title>
    <style>
        body {{ max-width: 64rem; margin: 3rem auto; padding: 0 1.25rem; background: #f3f8f8;
                color: #163540; font: 1rem/1.6 system-ui, sans-serif; }}
        h1 {{ line-height: 1.15; }}
        section {{ background: white; border: 1px solid #cbdfe3; border-radius: .75rem; padding: 1rem 1.5rem; }}
        a {{ color: #05656a; }}
    </style>
</head>
<body>
    <main>
        <h1>{escape(title)}</h1>
        {content}
    </main>
</body>
</html>
"""


def write_web(catalog):
    web = ROOT / "src/main/webapp"
    pages = sorted((cls for cls in catalog.values() if cls.name.endswith(".jsp")), key=lambda c: c.name)
    links = []
    for page in pages:
        name = page.name
        cases = sorted({label for label, _ in page.diagrams if not label.endswith(" / Vista")})
        title = re.sub(r"(?<!^)(?=[A-Z])", " ", name[:-4]).capitalize()
        links.append(f'<li><a href="{name}">{escape(title)}</a></li>')
        details = []
        for label in cases:
            roles = ", ".join(sorted({actor for actor, _ in page.actors[label]}))
            details.append(f"<li>{escape(label)}{f' · {escape(roles)}' if roles else ''}</li>")
        write(web / name, web_page(title, '<p><a href="index.html">Volver a Smylive</a></p>'
                                  '<section><h2>Casos de uso del diseño</h2><ul>' + "".join(details)
                                  + '</ul><p>Flujo HTTP pendiente de especificación.</p></section>', True))
    write(web / "index.html", web_page("Smylive", "<section><h2>Vistas del diseño</h2><ul>"
                                      + "".join(links) + "</ul></section>"))


def original_members(index, obj):
    def member(item):
        return {key: item[key] for key in ("name", "type", "visibility", "direction") if key in item}

    return {
        "id": obj["_id"],
        "paquete": scope(index, obj),
        "atributos": [member(x) for x in obj.get("attributes", [])],
        "operaciones": [dict(member(x), parametros=[member(p) for p in x.get("parameters", [])])
                        for x in obj.get("operations", [])],
    }


def write_trace(index, catalog, diagrams, use_case_count, decisions, digest):
    trace = {}
    for cls in sorted(catalog.values(), key=lambda c: c.qualified):
        java = cls.qualified in java_classes(catalog)
        file = f"src/main/java/{cls.qualified.replace('.', '/')}.java" if java else (
            f"src/main/webapp/{cls.name}" if cls.name.endswith(".jsp") else "java.util.ArrayList")
        trace[file] = {
            "definiciones_mdj": [original_members(index, index[identifier]) for identifier in cls.ids],
            "diagramas": [{"ruta": label, "id": identifier} for label, identifier in sorted(cls.diagrams)],
            "actores": {label: sorted(roles) for label, roles in sorted(cls.actors.items()) if roles},
            "relaciones": [dict(zip(("diagrama", "tipo", "origen", "destino", "extremos", "id"), v))
                           for v in sorted(cls.links)],
        }
    write(ROOT / "derivacion/trazabilidad.json",
          json.dumps({"sha256_mdj": digest, "archivos": trace}, ensure_ascii=False, indent=2) + "\n")
    notes = sorted(decisions)
    table = []
    for cls in sorted(catalog.values(), key=lambda c: c.qualified):
        if len(cls.ids) > 1 or len(cls.diagrams) > 1:
            table.append(f"| `{cls.qualified}` | {len(cls.ids)} | {len(cls.diagrams)} |")
    report = [
        "# Trazabilidad y decisiones de Smylive", "",
        f"Huella SHA-256 del MDJ empleado `{digest}`.", "",
        f"Se leyeron {len(diagrams)} diagramas de clases de Modelo de Diseño. La fuente contiene "
        f"{use_case_count} DCD de casos de uso y {len(diagrams)-use_case_count} diagramas técnicos.", "",
        "## Consolidación", "",
        "| Clasificador | Definiciones MDJ | Diagramas |", "|---|---:|---:|", *table, "",
        "## Decisiones para Java", "",
        "- Las declaraciones UML invertidas (`name=int`, `type=idPago:`) se leen como `int idPago`. "
        "Se interpretan el prefijo de retorno `: `, el genérico `List~PagoBean~` y la firma incrustada "
        "en `setNumeroSesionesEstimadas`. Los dos tipos escritos con `¡` se interpretan como interfaces con prefijo `I`.",
        "- `HorarioBean` tiene dos variantes porque `horaInicio` y `horaFin` son `String` en Agendar cita y `Time` "
        "en Horarios. Ambas clases conservan sus tipos. Las referencias de Horarios resuelven al paquete específico.",
        "- `Date` se importa de `java.util` y `Time` de `java.sql`. Se reutiliza `java.util.ArrayList`.",
        "- Los clasificadores JSP se materializan con el nombre de archivo original. Los formularios `Frm…` "
        "viven en el paquete de escritorio para evitar colisiones de archivo en Windows.",
        "- Los constructores de los servlets son públicos para el contenedor. Se conserva cada operación "
        "`doGet()` y `doPost()` modelada y se declaran las sobrecargas exigidas por Jakarta Servlet.",
        "- Las clases usadas como símbolos de rol `AS_…` y `POS` en diagramas técnicos representan actores. "
        "Los actores reales de los DCD se rastrean por asociación directa y mediante las fronteras enlazadas.",
        "- Los extremos de asociación con nombre generan campos con ese nombre. Las asociaciones sin rol, "
        "agregaciones, composiciones y dependencias conservan su traza en el JSON, donde se registra el extremo UML.",
        *("- " + note for note in notes), "",
        "## Comportamiento implementado", "",
        "Los Beans incluyen constructores, accesores y los miembros modelados. Las operaciones de cálculo "
        "elemental y las delegaciones que se deducen de las firmas tienen cuerpo ejecutable. El catálogo web "
        "y las JSP abren en el contenedor. Las operaciones cuya especificación carece de cuerpo funcional "
        "lanzan `UnsupportedOperationException` y los endpoints sin contrato responden HTTP 501. "
        "`ConexionBD` obtiene conexiones del recurso JNDI `java:comp/env/jdbc/Smylive` si el servidor lo define.", "",
        "La copia entregada para la fase 2 carece de los DCD de laboratorio, del avance alternativo y de seis "
        "variantes de escritorio enumerados en la auditoría anterior. Sus clasificadores se incluyen cuando "
        "aparecen en los diagramas técnicos de esta copia.", "",
    ]
    write(ROOT / "derivacion/DECISIONES.md", "\n".join(report))


def tree_line(path, prefix=""):
    layers = {name: i for i, name in enumerate(("bean", "dao", "service", "util", "controller", "view"))}
    children = sorted((c for c in path.iterdir() if c.name not in {"target", "__pycache__"}),
                      key=lambda c: (not c.is_dir(), layers.get(c.name, len(layers)), c.name.lower()))
    for position, child in enumerate(children, 1):
        last = position == len(children)
        yield prefix + ("└── " if last else "├── ") + child.name
        if child.is_dir():
            yield from tree_line(child, prefix + ("    " if last else "│   "))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("mdj", type=Path)
    args = parser.parse_args()
    raw = args.mdj.read_bytes()
    index = {obj["_id"]: obj for obj in named_refs(json.loads(raw))}
    diagrams = [obj for obj in index.values() if obj["_type"] == "UMLClassDiagram"
                and "Modelo de Diseño" in scope(index, obj)]
    use_case_count = sum(scope(index, obj)[-1] == "Diagrama de Clases" for obj in diagrams)
    catalog, decisions = derive(index, diagrams)
    classes = java_classes(catalog)
    known = simple_types(catalog)
    outputs = {}
    order = ("bean", "dao", "service", "util", "controller", "view")
    for qualified, cls in sorted(classes.items(), key=lambda item: (
            order.index(item[0].split(".")[3]), item[0].casefold())):
        path = ROOT / "src/main/java" / Path(*qualified.split(".")).with_suffix(".java")
        outputs[path] = java_source(cls, catalog, known)
    for path, content in outputs.items():
        write(path, content)
    write_web(catalog)
    write_trace(index, catalog, diagrams, use_case_count, decisions, sha256(raw).hexdigest())
    write(ROOT / "ARBOL.md", "# Árbol de Smylive para NetBeans\n\n"
          "La [tabla de consolidación](derivacion/DECISIONES.md#consolidación) identifica las clases "
          "reutilizadas y las definiciones UML fusionadas.\n\n"
          "```text\nSmylive-NetBeans/\n" + "\n".join(tree_line(ROOT)) + "\n```\n")
    print(f"{len(diagrams)} diagramas, {len(classes)} archivos Java y {len(catalog) - len(classes) - 1} JSP.")


if __name__ == "__main__":
    main()
