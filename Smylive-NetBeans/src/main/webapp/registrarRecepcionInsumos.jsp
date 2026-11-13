<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "5.2"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Recepción e ingreso al inventario · Smylive</title>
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
pe.com.smylive.bean.OrdenCompraBean b_OrdenCompraBean = dato(request.getAttribute("OrdenCompraBean"), pe.com.smylive.bean.OrdenCompraBean.class);
pe.com.smylive.bean.RecepcionBean b_RecepcionBean = dato(request.getAttribute("RecepcionBean"), pe.com.smylive.bean.RecepcionBean.class);
%>
<h1>Recepción e ingreso al inventario</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/RecepcionServlet">
<input type="hidden" name="_pantalla" value="registrarRecepcionInsumos">
<p class="readout"><strong>Orden N°:</strong> <%= mostrar("[auto] · Proveedor Ejemplo", (b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getCodigo())) %></p>
<div class="table-wrap"><table><thead><tr><th scope="col">Insumo</th><th scope="col">Pedido</th><th scope="col">Recibido</th></tr></thead><tbody data-editable><tr><td>Insumo Ejemplo A</td><td>[—]</td><td><label class="field"><span>Recibido</span><input type="number" id="cantidadRecibida" name="cantidadRecibida" aria-label="Recibido" placeholder="[—]"></label></td></tr><tr><td>Insumo Ejemplo B</td><td>[—]</td><td><label class="field"><span>Recibido</span><input type="number" name="cantidadRecibida" aria-label="Recibido" placeholder="[—]"></label></td></tr></tbody></table></div>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/RecepcionServlet" formmethod="post">Ingresar al inventario</button></div>
<% if (request.getAttribute("mensajeVista") == null) { %><p class="status example">Stock actualizado</p><% } %>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
