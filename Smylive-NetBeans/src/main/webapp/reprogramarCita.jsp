<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "2.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Reprogramar o cancelar cita · Smylive</title>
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
<h1>Reprogramar o cancelar cita</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/CitaServlet">
<input type="hidden" name="_pantalla" value="reprogramarCita">
<p class="readout"><strong>Cita actual:</strong> <%= mostrar("María Torres Quispe · [fecha] · 10:30", (b_CitaBean == null ? null : (Object) b_CitaBean.getFechaCita()), (b_CitaBean == null ? null : (Object) b_CitaBean.getHoraCita())) %></p>
<label class="field"><span>Nuevo bloque</span><select id="idHorario" name="idHorario" aria-label="Nuevo bloque"><option value="">[Seleccionar bloque disponible]</option><% Object opciones1 = request.getAttribute("horariosDisponibles"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.HorarioBean opcion1 = dato(fila, pe.com.smylive.bean.HorarioBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdHorario()) %>"<%= java.util.Objects.equals((b_CitaBean == null ? null : (Object) b_CitaBean.getIdHorario()), opcion1.getIdHorario()) ? " selected" : "" %>><%= mostrar("", opcion1.getHoraInicio()) %></option><% } } } else { %><% if ((b_CitaBean == null ? null : (Object) b_CitaBean.getIdHorario()) != null && !Integer.valueOf(0).equals((b_CitaBean == null ? null : (Object) b_CitaBean.getIdHorario()))) { %><option value="<%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdHorario()), "select") %>" selected><%= valorInput((b_CitaBean == null ? null : (Object) b_CitaBean.getIdHorario()), "select") %></option><% } %><% } %></select></label>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/consultarHorarios.jsp">Ver disponibilidad</a><button type="submit" class="button" name="_accion" value="reprogramarCita" formaction="<%= request.getContextPath() %>/CitaServlet" formmethod="post">Reprogramar</button><button type="submit" class="button" name="_accion" value="cancelarCita" formaction="<%= request.getContextPath() %>/CitaServlet" formmethod="post">Cancelar cita</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
