<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String estadoVista = (String) request.getAttribute("estadoVista"); if (estadoVista == null) estadoVista = request.getParameter("vista"); %>
<% String marcoPortal = "confirmacion".equals(estadoVista) ? "7.4" : "7.2"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar agendamiento de cita clínica · Smylive</title>
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Fredoka:wght@500;600;700&amp;family=Plus+Jakarta+Sans:wght@400;500;600;700;800&amp;display=swap" rel="stylesheet">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/smylive.css">
    <link rel="stylesheet" href="<%= request.getContextPath() %>/assets/portal.css">
    <script defer src="<%= request.getContextPath() %>/assets/smylive.js"></script>
    <script defer src="<%= request.getContextPath() %>/assets/portal.js"></script>
</head>
<body>
    <%@ include file="/WEB-INF/vistas/portal.jspf" %>
<article class="screen">
<% if ("confirmacion".equals(estadoVista)) { %>
<%
pe.com.smylive.bean.CitaBean b_CitaBean = dato(request.getAttribute("CitaBean"), pe.com.smylive.bean.CitaBean.class);
pe.com.smylive.bean.DetallePlanTratamientoBean b_DetallePlanTratamientoBean = dato(request.getAttribute("DetallePlanTratamientoBean"), pe.com.smylive.bean.DetallePlanTratamientoBean.class);
pe.com.smylive.bean.PacienteBean b_PacienteBean = dato(request.getAttribute("PacienteBean"), pe.com.smylive.bean.PacienteBean.class);
pe.com.smylive.bean.ProfesionalBean b_ProfesionalBean = dato(request.getAttribute("ProfesionalBean"), pe.com.smylive.bean.ProfesionalBean.class);
%>
<h1>Confirmación del agendamiento</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/CitaServlet">
<input type="hidden" name="_pantalla" value="registrarCita~confirmacion">
<input type="hidden" id="idPaciente" name="idPaciente" aria-label="Valor" value="<%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdPaciente()), "hidden") %>">
<input type="hidden" id="idProfesional" name="idProfesional" aria-label="Valor" value="<%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdProfesional()), "hidden") %>">
<input type="hidden" id="idProcedimiento" name="idProcedimiento" aria-label="Valor" value="<%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), "hidden") %>">
<p class="readout"><strong>Paciente:</strong> <%= mostrar("María Torres Quispe", (b_PacienteBean == null ? null : (Object) b_PacienteBean.getNombres()), (b_PacienteBean == null ? null : (Object) b_PacienteBean.getApellidos())) %></p>
<p class="readout"><strong>Fecha y hora:</strong> <%= mostrar("Miércoles · 10:30", (b_CitaBean == null ? null : (Object) b_CitaBean.getFechaCita()), (b_CitaBean == null ? null : (Object) b_CitaBean.getHoraCita())) %></p>
<p class="readout"><strong>Odontóloga:</strong> <%= mostrar("[Odontóloga]", (b_ProfesionalBean == null ? null : (Object) b_ProfesionalBean.getNombres())) %></p>
<p class="readout"><strong>Procedimiento:</strong> <%= mostrar("[—]", (b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getNombreProcedimiento())) %></p>
<p class="note">¿Confirmar el agendamiento?</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="agendarCita" formaction="<%= request.getContextPath() %>/CitaServlet" formmethod="post">Confirmar</button><a class="button secondary" href="<%= request.getContextPath() %>/consultarDisponibilidad.jsp">Cancelar</a></div>
<% if (request.getAttribute("mensajeVista") == null) { %><p class="status example">Cita agendada · Confirmación de cita emitida</p><% } %>
</form>
<nav class="portal-next" aria-label="Accesos relacionados"><a class="portal-next-link" href="<%= request.getContextPath() %>/confirmarCita.jsp">Ir a Confirmación y Recordatorio <span aria-hidden="true">→</span></a></nav>
<% } else { %>
<%
pe.com.smylive.bean.CitaBean b_CitaBean = dato(request.getAttribute("CitaBean"), pe.com.smylive.bean.CitaBean.class);
pe.com.smylive.bean.DetallePlanTratamientoBean b_DetallePlanTratamientoBean = dato(request.getAttribute("DetallePlanTratamientoBean"), pe.com.smylive.bean.DetallePlanTratamientoBean.class);
%>
<h1>Registrar agendamiento de cita clínica</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/CitaServlet">
<input type="hidden" name="_pantalla" value="registrarCita">
<p class="readout"><strong>Bloque:</strong> <%= mostrar("Miércoles · 10:30", (b_CitaBean == null ? null : (Object) b_CitaBean.getFechaCita()), (b_CitaBean == null ? null : (Object) b_CitaBean.getHoraCita())) %></p>
<label class="field"><span>Paciente</span><input type="number" id="idPaciente" name="idPaciente" aria-label="Paciente" value="<%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdPaciente()), "number") %>" placeholder="María Torres Quispe"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="buscarPacientePorDni" formaction="<%= request.getContextPath() %>/PacienteServlet" formmethod="get">Buscar</button></div>
<label class="field"><span>Procedimiento</span><select id="idProcedimiento" name="idProcedimiento" aria-label="Procedimiento"><option value="">[Seleccionar]</option><% Object opciones1 = request.getAttribute("procedimientos"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.DetallePlanTratamientoBean opcion1 = dato(fila, pe.com.smylive.bean.DetallePlanTratamientoBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdProcedimiento()) %>"<%= java.util.Objects.equals((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), opcion1.getIdProcedimiento()) ? " selected" : "" %>><%= mostrar("", opcion1.getNombreProcedimiento()) %></option><% } } } else { %><% if ((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()) != null && !Integer.valueOf(0).equals((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()))) { %><option value="<%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), "select") %>" selected><%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), "select") %></option><% } %><% } %></select></label>
<label class="field"><span>Odontóloga responsable</span><select id="idProfesional" name="idProfesional" aria-label="Odontóloga responsable"><option value="">[Odontóloga]</option><% Object opciones2 = request.getAttribute("profesionales"); if (opciones2 instanceof List<?>) { for (Object fila : (List<?>) opciones2) { pe.com.smylive.bean.ProfesionalBean opcion2 = dato(fila, pe.com.smylive.bean.ProfesionalBean.class); if (opcion2 != null) { %><option value="<%= seguro(opcion2.getIdProfesional()) %>"<%= java.util.Objects.equals((b_CitaBean == null ? null : (Object) b_CitaBean.getIdProfesional()), opcion2.getIdProfesional()) ? " selected" : "" %>><%= mostrar("", opcion2.getNombres()) %></option><% } } } else { %><% if ((b_CitaBean == null ? null : (Object) b_CitaBean.getIdProfesional()) != null && !Integer.valueOf(0).equals((b_CitaBean == null ? null : (Object) b_CitaBean.getIdProfesional()))) { %><option value="<%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdProfesional()), "select") %>" selected><%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdProfesional()), "select") %></option><% } %><% } %></select></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="agendarCita" formaction="<%= request.getContextPath() %>/CitaServlet" formmethod="post">Registrar agendamiento</button></div>
</form>
<% } %>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
