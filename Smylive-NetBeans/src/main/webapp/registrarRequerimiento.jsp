<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "5.3"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Requerimiento de reabastecimiento · Smylive</title>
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
pe.com.smylive.bean.RequerimientoBean b_RequerimientoBean = dato(request.getAttribute("RequerimientoBean"), pe.com.smylive.bean.RequerimientoBean.class);
%>
<h1>Requerimiento de reabastecimiento</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/InsumoServlet">
<input type="hidden" name="_pantalla" value="registrarRequerimiento">
<h2>Insumos a reabastecer</h2>
<div class="actions"><button type="button" class="button secondary" data-ui="detallePlan">+</button></div>
<div class="table-wrap"><table><thead><tr><th scope="col"></th><th scope="col">Insumo</th><th scope="col">Cantidad</th></tr></thead><tbody data-editable><tr><td><button class="button secondary" type="button" data-ui="remove" aria-label="Quitar fila">X</button></td><td><label class="field"><span>Insumo</span><select id="idInsumo" name="idInsumo" aria-label="Insumo"><option value="">Insumo Ejemplo A</option><option value="">Insumo Ejemplo B</option><% Object opciones1 = request.getAttribute("insumos"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.InsumoBean opcion1 = dato(fila, pe.com.smylive.bean.InsumoBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdInsumo()) %>"><%= mostrar("", opcion1.getNombre()) %></option><% } } } else { %><% } %></select></label></td><td><label class="field"><span>Cantidad</span><input type="number" id="cantidadSolicitada" name="cantidadSolicitada" aria-label="Cantidad" placeholder="[—]"></label></td></tr><tr><td><button class="button secondary" type="button" data-ui="remove" aria-label="Quitar fila">X</button></td><td><label class="field"><span>Insumo</span><select name="idInsumo" aria-label="Insumo"><option value="">Insumo Ejemplo B</option><option value="">Insumo Ejemplo A</option><% Object opciones2 = request.getAttribute("insumos"); if (opciones2 instanceof List<?>) { for (Object fila : (List<?>) opciones2) { pe.com.smylive.bean.InsumoBean opcion2 = dato(fila, pe.com.smylive.bean.InsumoBean.class); if (opcion2 != null) { %><option value="<%= seguro(opcion2.getIdInsumo()) %>"><%= mostrar("", opcion2.getNombre()) %></option><% } } } else { %><% } %></select></label></td><td><label class="field"><span>Cantidad</span><input type="number" name="cantidadSolicitada" aria-label="Cantidad" placeholder="[—]"></label></td></tr></tbody></table></div>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/InsumoServlet" formmethod="post">Registrar requerimiento</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
