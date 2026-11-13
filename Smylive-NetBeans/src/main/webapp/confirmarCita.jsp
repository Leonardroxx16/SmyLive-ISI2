<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "2.3"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Confirmación y recordatorio de cita · Smylive</title>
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
<h1>Confirmación y recordatorio de cita</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/CitaServlet">
<input type="hidden" name="_pantalla" value="confirmarCita">
<div class="table-wrap"><table><thead><tr><th scope="col">Paciente</th><th scope="col">Hora</th><th scope="col">Estado</th></tr></thead><tbody><% Object filas1 = request.getAttribute("citas"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.CitaBean item = dato(fila1, pe.com.smylive.bean.CitaBean.class); if (item != null) { %><tr><td><% pe.com.smylive.bean.PacienteBean asociado1 = dato(asociado(request.getAttribute("pacientesPorId"), item.getIdPaciente()), pe.com.smylive.bean.PacienteBean.class); %><%= asociado1 == null ? "" : mostrar("", asociado1.getNombres(), asociado1.getApellidos()) %></td><td><%= mostrar("", item.getHoraCita()) %></td><td><%= mostrar("", item.getEstadoCita()) %></td></tr><% } } } else { %><tr class="example"><td>María Torres</td><td>10:30 am</td><td>Confirmado</td></tr><tr class="example"><td>Jorge Peña</td><td>3:00 pm</td><td>Sin respuesta</td></tr><% } %></tbody></table></div>
<fieldset><legend>Registrar respuesta del paciente</legend><label class="option"><input type="radio" name="estadoCita" id="estadoCita" value="Confirmó"<%= "Confirmó".equals((b_CitaBean == null ? null : (Object) b_CitaBean.getEstadoCita())) ? " checked" : "" %>> Confirmó</label><label class="option"><input type="radio" name="estadoCita" value="Sin respuesta"<%= "Sin respuesta".equals((b_CitaBean == null ? null : (Object) b_CitaBean.getEstadoCita())) ? " checked" : "" %>> Sin respuesta</label></fieldset>
<div class="actions"><button type="submit" class="button" name="_accion" value="confirmarCita" formaction="<%= request.getContextPath() %>/CitaServlet" formmethod="post">Guardar respuesta</button><button type="submit" class="button" name="_accion" value="enviarRecordatorio" formaction="<%= request.getContextPath() %>/RecordatorioServlet" formmethod="post">Reenviar mensaje</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
