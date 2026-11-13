<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "3.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Presupuesto, laboratorio y registro en historia clínica · Smylive</title>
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
pe.com.smylive.bean.PresupuestoBean b_PresupuestoBean = dato(request.getAttribute("PresupuestoBean"), pe.com.smylive.bean.PresupuestoBean.class);
%>
<h1>Presupuesto, laboratorio y registro en historia clínica</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/PresupuestoServlet">
<input type="hidden" name="_pantalla" value="consultarPresupuesto">
<div class="table-wrap"><table><thead><tr><th scope="col">Pieza</th><th scope="col">Tratamiento</th><th scope="col">Cant.</th><th scope="col">Unitario</th><th scope="col">Total</th></tr></thead><tbody><% Object filas1 = request.getAttribute("detallesPlan"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.DetallePlanTratamientoBean item = dato(fila1, pe.com.smylive.bean.DetallePlanTratamientoBean.class); if (item != null) { %><tr><td><%= mostrar("", item.getPiezaDental()) %></td><td><%= mostrar("", item.getNombreProcedimiento()) %></td><td></td><td><%= mostrar("", item.getCostoProcedimiento()) %></td><td></td></tr><% } } } else { %><tr class="example"><td>[Pieza]</td><td>Curación</td><td>1</td><td>S/ ---</td><td>S/ ---</td></tr><tr class="example"><td>[Pieza]</td><td>Extracción</td><td>1</td><td>S/ ---</td><td>S/ ---</td></tr><tr class="example"><td>[Pieza]</td><td>Ortodoncia con brackets</td><td>1</td><td>S/ ---</td><td>S/ ---</td></tr><% } %></tbody></table></div>
<p class="readout"><strong>Total del plan:</strong> <%= mostrar("S/ ---", (b_PresupuestoBean == null ? null : (Object) b_PresupuestoBean.getCostoTotalEstimado())) %></p>
<label class="field"><span>Ajuste por caso</span><input type="number" data-sin-vinculo="true" aria-label="Ajuste por caso" placeholder="S/ ---"></label>
<h2>Orden de trabajo de laboratorio dental</h2>
<label class="field"><span>Laboratorio</span><input type="text" data-sin-vinculo="true" aria-label="Laboratorio"></label>
<label class="field"><span>Trabajo o aditamento requerido</span><textarea data-sin-vinculo="true" aria-label="Trabajo o aditamento requerido" placeholder="[—]"></textarea></label>
<div class="actions"><button type="button" class="button" disabled>Registrar orden de laboratorio</button><button type="submit" class="button" name="_accion" value="registrarPlanTratamiento" formaction="<%= request.getContextPath() %>/PlanTratamientoServlet" formmethod="post">Registrar plan en historia clínica</button></div>
</form>
<nav class="portal-next" aria-label="Accesos relacionados"><a class="portal-next-link" href="<%= request.getContextPath() %>/registrarAceptacionPlan.jsp">Ir a Decisión y Adelanto <span aria-hidden="true">→</span></a></nav>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
