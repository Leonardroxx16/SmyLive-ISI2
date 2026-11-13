"""Navegación del portal, enlazada a los estados de la matriz de vistas."""
from html import escape


# (id, título, icono, grupos de pasos en orden de trabajo)
MODULES = (
    ("inicio", "Inicio", "home", ()),
    ("agenda", "Agenda y Citas", "calendar", (
        ("Agenda de la clínica", "7.1 7.2 7.4 7.5 7.3"),
        ("Citas del paciente", "2.1 2.2 2.3 2.4 2.5"),
    )),
    ("historias", "Historias Clínicas", "folder", (("", "6.1 6.3 6.2 6.4 6.5"),)),
    ("plan", "Plan de Tratamiento", "clipboard", (("", "3.1 3.3 3.5 3.2 3.4 3.6"),)),
    ("derivaciones", "Consultas Externas y Derivaciones", "external", (("", "1.1 1.2 1.3 1.4 1.5 1.6"),)),
    ("horarios", "Horarios de Especialistas", "clock", (("", "8.3 8.1 8.5 8.2 8.4"),)),
    ("caja", "Caja y Cobranza", "wallet", (("", "4.1 4.2 4.5 4.3 4.4"),)),
    ("inventario", "Inventario y Compras", "box", (("", "5.1 5.3 5.5 5.2 5.4 5.6"),)),
)

SHORT = {
    "3.1": "Diagnosticar y Odontograma",
    "3.3": "Elaborar Plan",
    "3.5": "Presupuesto y Laboratorio",
    "3.2": "Decisión y Adelanto",
    "3.4": "Avance de Sesión",
    "3.6": "Finalizar y Orden de Saldo",
}

CONTINUE = {
    "6.3": (("Ir a Registrar Evolución", "6.2"), ("Adjuntar Radiografía", "6.4")),
    "6.2": (("Adjuntar Radiografía", "6.4"),),
    "3.5": (("Ir a Decisión y Adelanto", "3.2"),),
    "3.4": (("Ir a Orden de Saldo", "3.6"),),
    "4.1": (("Registrar Pago / POS", "4.5"),),
    "7.4": (("Ir a Confirmación y Recordatorio", "2.3"),),
}


def java_string(value):
    return '"' + value.replace("\\", "\\\\").replace('"', '\\"') + '"'


def java_array(values):
    return "{" + ", ".join(map(java_string, values)) + "}"


def navigation_data(screens):
    by_frame = {s.frame: s for s in screens}
    ordered = [frame for _, _, _, groups in MODULES for _, steps in groups for frame in steps.split()]
    assert len(ordered) == len(by_frame) and set(ordered) == set(by_frame)
    rows = []
    for module, _, _, groups in MODULES:
        for group, steps in groups:
            for frame in steps.split():
                screen = by_frame[frame]
                url = screen.file + ".jsp" + ("?vista=" + screen.state if screen.state else "")
                rows.append(java_array((frame, module, group, screen.title, url, SHORT.get(frame, screen.title))))
    modules = ",\n        ".join(java_array(row[:3]) for row in MODULES)
    views = ",\n        ".join(rows)
    return f"""<%@ page pageEncoding="UTF-8" %>
<%!
    private static final String[][] MODULOS_PORTAL = {{
        {modules}
    }};
    private static final String[][] VISTAS_PORTAL = {{
        {views}
    }};
%>
"""


def frame_variable(states, default):
    expression = java_string(default.frame)
    for state in reversed(states):
        if state is not default:
            expression = f'{java_string(state.state)}.equals(estadoVista) ? {java_string(state.frame)} : {expression}'
    return f'<% String marcoPortal = {expression}; %>\n'


def next_actions(screen, by_frame, url):
    actions = CONTINUE.get(screen.frame)
    if not actions:
        return ""
    links = []
    for label, frame in actions:
        target = by_frame[frame]
        dest = target.file + ("#" + target.state if target.state else "")
        links.append(f'<a class="portal-next-link" href="{url(dest)}">{escape(label)} <span aria-hidden="true">→</span></a>')
    return '<nav class="portal-next" aria-label="Accesos relacionados">' + "".join(links) + "</nav>"
