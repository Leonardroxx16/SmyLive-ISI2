<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "2.4"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar asistencia o inasistencia · Smylive</title>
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
<h1>Registrar asistencia o inasistencia</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/CitaServlet">
<input type="hidden" name="_pantalla" value="registrarAsistencia">
<p class="readout"><%= mostrar("María Torres Quispe · [fecha] · 10:30", (b_CitaBean == null ? null : (Object) b_CitaBean.getFechaCita()), (b_CitaBean == null ? null : (Object) b_CitaBean.getHoraCita())) %></p>
<fieldset><legend>Asistencia</legend><label class="option"><input type="radio" name="estadoCita" id="estadoCita" value="Asistió"<%= "Asistió".equals((b_CitaBean == null ? null : (Object) b_CitaBean.getEstadoCita())) ? " checked" : "" %>> Asistió</label><label class="option"><input type="radio" name="estadoCita" value="No asistió"<%= "No asistió".equals((b_CitaBean == null ? null : (Object) b_CitaBean.getEstadoCita())) ? " checked" : "" %>> No asistió</label></fieldset>
<p class="readout"><strong>Estado resultante:</strong> <%= mostrar("Atendida / No asistió", (b_CitaBean == null ? null : (Object) b_CitaBean.getEstadoCita())) %></p>
<div class="actions"><button type="submit" class="button" name="_accion" value="enviarRecordatorio" formaction="<%= request.getContextPath() %>/RecordatorioServlet" formmethod="post">Reenviar pendientes</button><button type="submit" class="button" name="_accion" value="registrarAsistencia" formaction="<%= request.getContextPath() %>/CitaServlet" formmethod="post">Guardar asistencia</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
