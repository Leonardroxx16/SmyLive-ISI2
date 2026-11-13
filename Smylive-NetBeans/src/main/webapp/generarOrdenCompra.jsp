<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "5.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Orden de compra a proveedor · Smylive</title>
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
%>
<h1>Orden de compra a proveedor</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/OrdenCompraServlet">
<input type="hidden" name="_pantalla" value="generarOrdenCompra">
<label class="field"><span>Proveedor (catálogo de autorizados)</span><select id="idProveedor" name="idProveedor" aria-label="Proveedor (catálogo de autorizados)"><option value="">[Proveedor Ejemplo]</option><% Object opciones1 = request.getAttribute("proveedores"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.ProveedorBean opcion1 = dato(fila, pe.com.smylive.bean.ProveedorBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdProveedor()) %>"<%= java.util.Objects.equals((b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getIdProveedor()), opcion1.getIdProveedor()) ? " selected" : "" %>><%= mostrar("", opcion1.getRazonSocial()) %></option><% } } } else { %><% if ((b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getIdProveedor()) != null && !Integer.valueOf(0).equals((b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getIdProveedor()))) { %><option value="<%= valorInput((b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getIdProveedor()), "select") %>" selected><%= valorInput((b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getIdProveedor()), "select") %></option><% } %><% } %></select></label>
<div class="table-wrap"><table><thead><tr><th scope="col">Insumo</th><th scope="col">Cantidad</th></tr></thead><tbody><% Object filas2 = request.getAttribute("requerimientos"); if (filas2 instanceof List<?>) { for (Object fila2 : (List<?>) filas2) { pe.com.smylive.bean.RequerimientoBean item = dato(fila2, pe.com.smylive.bean.RequerimientoBean.class); if (item != null) { %><tr><td><% pe.com.smylive.bean.InsumoBean asociado2 = dato(asociado(request.getAttribute("insumosPorId"), item.getIdInsumo()), pe.com.smylive.bean.InsumoBean.class); %><%= asociado2 == null ? "" : mostrar("", asociado2.getNombre()) %></td><td><%= mostrar("", item.getCantidadSolicitada()) %></td></tr><% } } } else { %><tr class="example"><td>Insumo Ejemplo A</td><td>[—]</td></tr><tr class="example"><td>Insumo Ejemplo B</td><td>[—]</td></tr><% } %></tbody></table></div>
<p class="readout"><strong>Envío de la orden:</strong> [medio por definir]</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/OrdenCompraServlet" formmethod="post">Generar y enviar orden</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
