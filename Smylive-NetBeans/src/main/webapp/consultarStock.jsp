<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "5.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Reporte de stock crítico · Smylive</title>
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
pe.com.smylive.bean.InsumoBean b_InsumoBean = dato(request.getAttribute("InsumoBean"), pe.com.smylive.bean.InsumoBean.class);
%>
<h1>Reporte de stock crítico</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/InsumoServlet">
<input type="hidden" name="_pantalla" value="consultarStock">
<p class="readout"><strong>Sede:</strong> <%= mostrar("[—]", (b_InsumoBean == null ? null : (Object) b_InsumoBean.getIdSede())) %></p>
<div class="table-wrap"><table><thead><tr><th scope="col">Insumo</th><th scope="col">Stock</th><th scope="col">Mínimo</th></tr></thead><tbody><% Object filas1 = request.getAttribute("insumos"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.InsumoBean item = dato(fila1, pe.com.smylive.bean.InsumoBean.class); if (item != null) { %><tr><td><%= mostrar("", item.getNombre()) %></td><td><%= mostrar("", item.getStockActual()) %></td><td><%= mostrar("", item.getStockMinimo()) %></td></tr><% } } } else { %><tr class="example"><td>Insumo Ejemplo A</td><td>[n]</td><td>[n]</td></tr><tr class="example"><td>Insumo Ejemplo B</td><td>[n]</td><td>[n]</td></tr><% } %></tbody></table></div>
<p class="note">Insumos con stock en el nivel mínimo o por debajo</p>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/registrarRequerimiento.jsp">Registrar requerimiento</a></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
