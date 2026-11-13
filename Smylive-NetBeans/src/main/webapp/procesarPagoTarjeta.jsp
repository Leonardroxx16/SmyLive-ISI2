<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "4.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Pago con tarjeta POS · Smylive</title>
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
pe.com.smylive.bean.PagoBean b_PagoBean = dato(request.getAttribute("PagoBean"), pe.com.smylive.bean.PagoBean.class);
pe.com.smylive.bean.RecargoBean b_RecargoBean = dato(request.getAttribute("RecargoBean"), pe.com.smylive.bean.RecargoBean.class);
%>
<h1>Pago con tarjeta POS</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/PagoServlet">
<input type="hidden" name="_pantalla" value="procesarPagoTarjeta">
<p class="readout"><strong>Monto:</strong> <%= mostrar("S/ 1,400", (b_PagoBean == null ? null : (Object) b_PagoBean.getMonto())) %></p>
<p class="readout"><strong>Recargo por comisión bancaria:</strong> <%= mostrar("3% (S/ 42)", (b_RecargoBean == null ? null : (Object) b_RecargoBean.getPorcentaje()), (b_RecargoBean == null ? null : (Object) b_RecargoBean.getMontoRecargo())) %></p>
<p class="readout"><strong>Total a cobrar:</strong> <%= mostrar("S/ 1,442", (b_RecargoBean == null ? null : (Object) b_RecargoBean.getTotalConRecargo())) %></p>
<p class="readout"><strong>Estado del POS:</strong> esperando respuesta</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/PagoServlet" formmethod="post">Enviar al POS</button></div>
<% if (request.getAttribute("mensajeVista") == null) { %><p class="status example">Pago rechazado por el POS. Reintente o elija otro método.</p><% } %>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/PagoServlet" formmethod="post">Reintentar</button><a class="button secondary" href="<%= request.getContextPath() %>/registrarPago.jsp">Elegir otro método</a></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
