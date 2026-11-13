<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "5.6"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Comprobante de pago a proveedor · Smylive</title>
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
pe.com.smylive.bean.ComprobantePagoBean b_ComprobantePagoBean = dato(request.getAttribute("ComprobantePagoBean"), pe.com.smylive.bean.ComprobantePagoBean.class);
pe.com.smylive.bean.OrdenCompraBean b_OrdenCompraBean = dato(request.getAttribute("OrdenCompraBean"), pe.com.smylive.bean.OrdenCompraBean.class);
%>
<h1>Comprobante de pago a proveedor</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/RecepcionServlet">
<input type="hidden" name="_pantalla" value="registrarComprobantePago">
<p class="readout"><%= mostrar("Proveedor Ejemplo · Orden N° [auto]", (b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getCodigo())) %></p>
<label class="field"><span>N° de comprobante</span><input type="text" id="numero" name="numero" aria-label="N° de comprobante" value="<%= valorInput((b_ComprobantePagoBean == null ? null : (Object) b_ComprobantePagoBean.getNumero()), "text") %>" placeholder="[—]"></label>
<label class="field"><span>Monto</span><input type="number" id="monto" name="monto" aria-label="Monto" step="0.01" value="<%= valorInput((b_ComprobantePagoBean == null ? null : (Object) b_ComprobantePagoBean.getMonto()), "decimal") %>" placeholder="S/ ---"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/RecepcionServlet" formmethod="post">Registrar comprobante de pago</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
