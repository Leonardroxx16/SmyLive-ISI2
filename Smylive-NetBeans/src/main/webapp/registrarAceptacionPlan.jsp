<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "3.2"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Decisión del plan y orden de adelanto · Smylive</title>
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
pe.com.smylive.bean.OrdenPagoAdelantoBean b_OrdenPagoAdelantoBean = dato(request.getAttribute("OrdenPagoAdelantoBean"), pe.com.smylive.bean.OrdenPagoAdelantoBean.class);
pe.com.smylive.bean.PacienteBean b_PacienteBean = dato(request.getAttribute("PacienteBean"), pe.com.smylive.bean.PacienteBean.class);
pe.com.smylive.bean.PlanTratamientoBean b_PlanTratamientoBean = dato(request.getAttribute("PlanTratamientoBean"), pe.com.smylive.bean.PlanTratamientoBean.class);
%>
<h1>Decisión del plan y orden de adelanto</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/PlanTratamientoServlet">
<input type="hidden" name="_pantalla" value="registrarAceptacionPlan">
<p class="readout"><strong>Paciente:</strong> <%= mostrar("María Torres Quispe", (b_PacienteBean == null ? null : (Object) b_PacienteBean.getNombres()), (b_PacienteBean == null ? null : (Object) b_PacienteBean.getApellidos())) %></p>
<p class="readout"><strong>Total del plan:</strong> <%= mostrar("S/ ---", (b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getCostoTotal())) %></p>
<p class="readout"><strong>Estado:</strong> <%= mostrar("Propuesto", (b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getEstadoPlan())) %></p>
<fieldset><legend>Decisión del paciente</legend><label class="option"><input type="radio" name="estadoPlan" id="estadoPlan" value="Aceptado"<%= "Aceptado".equals((b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getEstadoPlan())) ? " checked" : "" %>> Aceptado</label><label class="option"><input type="radio" name="estadoPlan" value="Rechazado"<%= "Rechazado".equals((b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getEstadoPlan())) ? " checked" : "" %>> Rechazado</label></fieldset>
<div class="actions"><button type="submit" class="button" name="_accion" value="registrarAceptacionPlan" formaction="<%= request.getContextPath() %>/PlanTratamientoServlet" formmethod="post">Registrar decisión</button></div>
<h2>Orden de pago por adelanto (solo si el plan requiere laboratorio o aditamentos)</h2>
<p class="readout"><strong>Adelanto (50%):</strong> <%= mostrar("S/ ---", (b_OrdenPagoAdelantoBean == null ? null : (Object) b_OrdenPagoAdelantoBean.getMontoAdelanto())) %></p>
<div class="actions"><button type="submit" class="button" name="_accion" value="generarOrdenAdelanto" formaction="<%= request.getContextPath() %>/OrdenPagoAdelantoServlet" formmethod="post">Generar orden de pago</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
