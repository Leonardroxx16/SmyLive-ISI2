<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "4.3"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Comprobante de pago electrónico · Smylive</title>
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
pe.com.smylive.bean.ComprobanteBean b_ComprobanteBean = dato(request.getAttribute("ComprobanteBean"), pe.com.smylive.bean.ComprobanteBean.class);
%>
<h1>Comprobante de pago electrónico</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/ComprobanteServlet">
<input type="hidden" name="_pantalla" value="emitirComprobante">
<fieldset><legend>Tipo de comprobante</legend><label class="option"><input type="radio" name="tipo" id="tipo" value="Factura electrónica (cliente con RUC)"<%= "Factura electrónica (cliente con RUC)".equals((b_ComprobanteBean == null ? null : (Object) b_ComprobanteBean.getTipo())) ? " checked" : "" %>> Factura electrónica (cliente con RUC)</label><label class="option"><input type="radio" name="tipo" value="Boleta de venta electrónica (cliente con DNI)"<%= "Boleta de venta electrónica (cliente con DNI)".equals((b_ComprobanteBean == null ? null : (Object) b_ComprobanteBean.getTipo())) ? " checked" : "" %>> Boleta de venta electrónica (cliente con DNI)</label></fieldset>
<label class="field"><span>RUC o DNI</span><input type="text" data-sin-vinculo="true" aria-label="RUC o DNI" placeholder="77859612"></label>
<label class="field"><span>Nombre o razón social</span><input type="text" data-sin-vinculo="true" aria-label="Nombre o razón social" placeholder="[—]"></label>
<p class="readout"><strong>Monto:</strong> <%= mostrar("S/ 1,400", (b_ComprobanteBean == null ? null : (Object) b_ComprobanteBean.getTotal())) %></p>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/ComprobanteServlet" formmethod="post">Emitir comprobante</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
