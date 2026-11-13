<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "2.2"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar cita dental · Smylive</title>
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
<%
pe.com.smylive.bean.CitaBean b_CitaBean = dato(request.getAttribute("CitaBean"), pe.com.smylive.bean.CitaBean.class);
%>
<h1>Registrar cita dental</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/CitaServlet">
<input type="hidden" name="_pantalla" value="agendarCita">
<p class="readout"><strong>Bloque:</strong> <%= mostrar("[fecha] · 10:30 · Odontóloga", (b_CitaBean == null ? null : (Object) b_CitaBean.getFechaCita()), (b_CitaBean == null ? null : (Object) b_CitaBean.getHoraCita())) %></p>
<label class="field"><span>Paciente</span><input type="number" id="idPaciente" name="idPaciente" aria-label="Paciente" value="<%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdPaciente()), "number") %>" placeholder="María Torres Quispe"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="buscarPacientePorDni" formaction="<%= request.getContextPath() %>/PacienteServlet" formmethod="get">Buscar</button></div>
<label class="field"><span>Tipo de cita</span><select data-sin-vinculo="true" aria-label="Tipo de cita"><option value="Seleccionar">Seleccionar</option></select></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="agendarCita" formaction="<%= request.getContextPath() %>/CitaServlet" formmethod="post">Guardar cita</button></div>
<% if (request.getAttribute("mensajeVista") == null) { %><p class="status example">Cita registrada · Estado: Programada</p><% } %>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
