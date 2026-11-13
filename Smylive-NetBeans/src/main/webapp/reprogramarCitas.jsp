<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "8.4"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Reprogramación masiva de citas · Smylive</title>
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
pe.com.smylive.bean.ReprogramacionBean b_ReprogramacionBean = dato(request.getAttribute("ReprogramacionBean"), pe.com.smylive.bean.ReprogramacionBean.class);
%>
<h1>Reprogramación masiva de citas</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/ReprogramacionServlet">
<input type="hidden" name="_pantalla" value="reprogramarCitas">
<div class="table-wrap"><table><thead><tr><th scope="col">Paciente</th><th scope="col">Cita original</th><th scope="col">Nuevo bloque</th><th scope="col">Aviso</th></tr></thead><tbody data-editable><tr><td>María Torres</td><td>Mié 10:30</td><td><label class="field"><span>Nuevo bloque</span><select id="idHorarioDestino" name="idHorarioDestino" aria-label="Nuevo bloque"><option value="">[Seleccionar]</option><% Object opciones1 = request.getAttribute("horariosDisponibles"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.horarios.HorarioBean opcion1 = dato(fila, pe.com.smylive.bean.horarios.HorarioBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdHorario()) %>"><%= mostrar("", opcion1.getHoraInicio()) %></option><% } } } else { %><% } %></select></label></td><td>Pendiente</td></tr><tr><td>Jorge Peña</td><td>Mié 11:30</td><td><label class="field"><span>Nuevo bloque</span><select name="idHorarioDestino" aria-label="Nuevo bloque"><option value="">[Seleccionar]</option><% Object opciones2 = request.getAttribute("horariosDisponibles"); if (opciones2 instanceof List<?>) { for (Object fila : (List<?>) opciones2) { pe.com.smylive.bean.horarios.HorarioBean opcion2 = dato(fila, pe.com.smylive.bean.horarios.HorarioBean.class); if (opcion2 != null) { %><option value="<%= seguro(opcion2.getIdHorario()) %>"><%= mostrar("", opcion2.getHoraInicio()) %></option><% } } } else { %><% } %></select></label></td><td>Pendiente</td></tr></tbody></table></div>
<p class="note">El aviso al paciente se envía por WhatsApp al reprogramar.</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="confirmarReprogramacionMasiva" formaction="<%= request.getContextPath() %>/ReprogramacionServlet" formmethod="post">Reprogramar y notificar</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
