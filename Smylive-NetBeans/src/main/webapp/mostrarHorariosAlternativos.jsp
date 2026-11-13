<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "7.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Cruce de horarios detectado · Smylive</title>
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
pe.com.smylive.bean.HorarioBean b_HorarioBean = dato(request.getAttribute("HorarioBean"), pe.com.smylive.bean.HorarioBean.class);
%>
<h1>Cruce de horarios detectado</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HorarioServlet">
<input type="hidden" name="_pantalla" value="mostrarHorariosAlternativos">
<p class="note">El bloque seleccionado se cruza con otra cita.</p>
<h2>Bloques alternativos sugeridos</h2>
<fieldset><legend></legend><label class="option"><input type="radio" name="idHorario" id="idHorario" value="Mié 11:30"<%= "Mié 11:30".equals((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdHorario())) ? " checked" : "" %>> Mié 11:30</label><label class="option"><input type="radio" name="idHorario" value="Vie 09:00"<%= "Vie 09:00".equals((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdHorario())) ? " checked" : "" %>> Vie 09:00</label><label class="option"><input type="radio" name="idHorario" value="Vie 10:30"<%= "Vie 10:30".equals((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdHorario())) ? " checked" : "" %>> Vie 10:30</label></fieldset>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/registrarCita.jsp">Usar bloque sugerido</a><a class="button secondary" href="<%= request.getContextPath() %>/consultarDisponibilidad.jsp">Volver al calendario</a></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
