<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "4.2"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar pago de tratamiento · Smylive</title>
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
pe.com.smylive.bean.PagoBean b_PagoBean = dato(request.getAttribute("PagoBean"), pe.com.smylive.bean.PagoBean.class);
%>
<h1>Registrar pago de tratamiento</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/PagoServlet">
<input type="hidden" name="_pantalla" value="registrarPago">
<p class="readout"><%= mostrar("Orden 1 Adelanto", (b_OrdenPagoAdelantoBean == null ? null : (Object) b_OrdenPagoAdelantoBean.getCodigoOrden()), (b_OrdenPagoAdelantoBean == null ? null : (Object) b_OrdenPagoAdelantoBean.getConcepto())) %></p>
<p class="readout"><strong>Monto a cobrar:</strong> <%= mostrar("S/ 1,400", (b_PagoBean == null ? null : (Object) b_PagoBean.getMonto())) %></p>
<label class="field"><span>Método de pago</span><select id="metodoPago" name="metodoPago" aria-label="Método de pago"><option value="Yape"<%= "Yape".equals(String.valueOf((b_PagoBean == null ? null : (Object) b_PagoBean.getMetodoPago()))) ? " selected" : "" %>>Yape</option><option value="Plin"<%= "Plin".equals(String.valueOf((b_PagoBean == null ? null : (Object) b_PagoBean.getMetodoPago()))) ? " selected" : "" %>>Plin</option><option value="Transferencia"<%= "Transferencia".equals(String.valueOf((b_PagoBean == null ? null : (Object) b_PagoBean.getMetodoPago()))) ? " selected" : "" %>>Transferencia</option><option value="Tarjeta POS"<%= "Tarjeta POS".equals(String.valueOf((b_PagoBean == null ? null : (Object) b_PagoBean.getMetodoPago()))) ? " selected" : "" %>>Tarjeta POS</option></select></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/PagoServlet" formmethod="post">Registrar pago</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
