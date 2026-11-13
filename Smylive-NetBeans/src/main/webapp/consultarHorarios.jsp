<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "2.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Consultar disponibilidad de horarios · Smylive</title>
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
pe.com.smylive.bean.DetallePlanTratamientoBean b_DetallePlanTratamientoBean = dato(request.getAttribute("DetallePlanTratamientoBean"), pe.com.smylive.bean.DetallePlanTratamientoBean.class);
pe.com.smylive.bean.ReservaTurnoBean b_ReservaTurnoBean = dato(request.getAttribute("ReservaTurnoBean"), pe.com.smylive.bean.ReservaTurnoBean.class);
%>
<h1>Consultar disponibilidad de horarios</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/ReservaTurnoServlet">
<input type="hidden" name="_pantalla" value="consultarHorarios">
<label class="field"><span>Especialista</span><select id="idPersonalMedico" name="idPersonalMedico" aria-label="Especialista"><option value="">[Odontóloga]</option><% Object opciones1 = request.getAttribute("especialistas"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.EspecialistaBean opcion1 = dato(fila, pe.com.smylive.bean.EspecialistaBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdPersonalMedico()) %>"<%= java.util.Objects.equals((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdPersonalMedico()), opcion1.getIdPersonalMedico()) ? " selected" : "" %>><%= mostrar("", opcion1.getNombres(), opcion1.getApellidos()) %></option><% } } } else { %><% if ((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdPersonalMedico()) != null && !Integer.valueOf(0).equals((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdPersonalMedico()))) { %><option value="<%= valorInput((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdPersonalMedico()), "select") %>" selected><%= valorInput((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdPersonalMedico()), "select") %></option><% } %><% } %></select></label>
<label class="field"><span>Procedimiento</span><select id="idProcedimiento" name="idProcedimiento" aria-label="Procedimiento"><option value="">[Seleccionar]</option><% Object opciones2 = request.getAttribute("procedimientos"); if (opciones2 instanceof List<?>) { for (Object fila : (List<?>) opciones2) { pe.com.smylive.bean.DetallePlanTratamientoBean opcion2 = dato(fila, pe.com.smylive.bean.DetallePlanTratamientoBean.class); if (opcion2 != null) { %><option value="<%= seguro(opcion2.getIdProcedimiento()) %>"<%= java.util.Objects.equals((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), opcion2.getIdProcedimiento()) ? " selected" : "" %>><%= mostrar("", opcion2.getNombreProcedimiento()) %></option><% } } } else { %><% if ((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()) != null && !Integer.valueOf(0).equals((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()))) { %><option value="<%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), "select") %>" selected><%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), "select") %></option><% } %><% } %></select></label>
<label class="field"><span>Fecha</span><input type="date" id="fechaTurno" name="fechaTurno" aria-label="Fecha" value="<%= valorInput((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getFechaTurno()), "date") %>"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="consultarHorariosDisponibles" formaction="<%= request.getContextPath() %>/ReservaTurnoServlet" formmethod="get">Consultar disponibilidad</button></div>
<h2>Bloques disponibles</h2>
<fieldset><legend></legend><label class="option"><input type="radio" name="idReserva" id="idReserva" value="09:00"<%= "09:00".equals((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdReserva())) ? " checked" : "" %>> 09:00</label><label class="option"><input type="radio" name="idReserva" value="10:30"<%= "10:30".equals((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdReserva())) ? " checked" : "" %>> 10:30</label><label class="option"><input type="radio" name="idReserva" value="11:30"<%= "11:30".equals((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdReserva())) ? " checked" : "" %>> 11:30</label><label class="option"><input type="radio" name="idReserva" value="15:00"<%= "15:00".equals((b_ReservaTurnoBean == null ? null : (Object) b_ReservaTurnoBean.getIdReserva())) ? " checked" : "" %>> 15:00</label></fieldset>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/agendarCita.jsp">Registrar cita en este bloque</a></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
