<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "4.4"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Cuadre de caja diario · Smylive</title>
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
%>
<h1>Cuadre de caja diario</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/PagoServlet">
<input type="hidden" name="_pantalla" value="generarReporte">
<label class="field"><span>Fecha</span><input type="date" id="fechaPago" name="fechaPago" aria-label="Fecha" value="<%= valorInput((b_PagoBean == null ? null : (Object) b_PagoBean.getFechaPago()), "date") %>"></label>
<label class="field"><span>Sede</span><select data-sin-vinculo="true" aria-label="Sede"><option value="">[—]</option></select></label>
<div class="table-wrap"><table><thead><tr><th scope="col">Método de pago</th><th scope="col">Total</th></tr></thead><tbody><% Object filas1 = request.getAttribute("totalesPorMetodo"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.PagoBean item = dato(fila1, pe.com.smylive.bean.PagoBean.class); if (item != null) { %><tr><td><%= mostrar("", item.getMetodoPago()) %></td><td><%= mostrar("", item.getMonto()) %></td></tr><% } } } else { %><tr class="example"><td>Yape / Plin</td><td>S/ ---</td></tr><tr class="example"><td>Transferencia</td><td>S/ ---</td></tr><tr class="example"><td>Tarjeta POS</td><td>S/ ---</td></tr><tr class="example"><td>Total del día</td><td>S/ ---</td></tr><% } %></tbody></table></div>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/PagoServlet" formmethod="post">Cerrar caja</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
