<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "5.4"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Devolución de insumos defectuosos · Smylive</title>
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
pe.com.smylive.bean.DevolucionBean b_DevolucionBean = dato(request.getAttribute("DevolucionBean"), pe.com.smylive.bean.DevolucionBean.class);
pe.com.smylive.bean.OrdenCompraBean b_OrdenCompraBean = dato(request.getAttribute("OrdenCompraBean"), pe.com.smylive.bean.OrdenCompraBean.class);
%>
<h1>Devolución de insumos defectuosos</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/InsumoServlet">
<input type="hidden" name="_pantalla" value="devolverInsumosDefectuosos">
<p class="readout"><strong>Orden N°:</strong> <%= mostrar("[auto] · Proveedor Ejemplo", (b_OrdenCompraBean == null ? null : (Object) b_OrdenCompraBean.getCodigo())) %></p>
<label class="field"><span>Insumo</span><select id="idInsumo" name="idInsumo" aria-label="Insumo"><option value="">[Seleccionar]</option><% Object opciones1 = request.getAttribute("insumos"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.InsumoBean opcion1 = dato(fila, pe.com.smylive.bean.InsumoBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdInsumo()) %>"<%= java.util.Objects.equals((b_DevolucionBean == null ? null : (Object) b_DevolucionBean.getIdInsumo()), opcion1.getIdInsumo()) ? " selected" : "" %>><%= mostrar("", opcion1.getNombre()) %></option><% } } } else { %><% if ((b_DevolucionBean == null ? null : (Object) b_DevolucionBean.getIdInsumo()) != null && !Integer.valueOf(0).equals((b_DevolucionBean == null ? null : (Object) b_DevolucionBean.getIdInsumo()))) { %><option value="<%= valorInput((b_DevolucionBean == null ? null : (Object) b_DevolucionBean.getIdInsumo()), "select") %>" selected><%= valorInput((b_DevolucionBean == null ? null : (Object) b_DevolucionBean.getIdInsumo()), "select") %></option><% } %><% } %></select></label>
<label class="field"><span>Cantidad defectuosa</span><input type="number" id="cantidad" name="cantidad" aria-label="Cantidad defectuosa" value="<%= valorInput((b_DevolucionBean == null ? null : (Object) b_DevolucionBean.getCantidad()), "number") %>" placeholder="[—]"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/InsumoServlet" formmethod="post">Registrar devolución</button></div>
<p class="note">El sistema descuenta lo devuelto del ingreso.</p>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
