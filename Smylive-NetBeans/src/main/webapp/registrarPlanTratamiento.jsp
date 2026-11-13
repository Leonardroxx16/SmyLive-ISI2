<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "3.3"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Elaborar plan de tratamiento · Smylive</title>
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
pe.com.smylive.bean.DetallePlanTratamientoBean b_DetallePlanTratamientoBean = dato(request.getAttribute("DetallePlanTratamientoBean"), pe.com.smylive.bean.DetallePlanTratamientoBean.class);
pe.com.smylive.bean.PacienteBean b_PacienteBean = dato(request.getAttribute("PacienteBean"), pe.com.smylive.bean.PacienteBean.class);
pe.com.smylive.bean.PlanTratamientoBean b_PlanTratamientoBean = dato(request.getAttribute("PlanTratamientoBean"), pe.com.smylive.bean.PlanTratamientoBean.class);
%>
<h1>Elaborar plan de tratamiento</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/PlanTratamientoServlet">
<input type="hidden" name="_pantalla" value="registrarPlanTratamiento">
<p class="readout"><%= mostrar("María Torres Quispe", (b_PacienteBean == null ? null : (Object) b_PacienteBean.getNombres()), (b_PacienteBean == null ? null : (Object) b_PacienteBean.getApellidos())) %></p>
<h2>Tratamientos del plan</h2>
<div class="actions"><button type="button" class="button secondary" data-ui="detallePlan">+</button></div>
<div class="table-wrap"><table><thead><tr><th scope="col">Pieza</th><th scope="col">Tratamiento</th><th scope="col">Cantidad</th></tr></thead><tbody data-editable><tr><td><label class="field"><span>Pieza</span><input type="text" id="piezaDental" name="piezaDental" aria-label="Pieza" placeholder="[Pieza]"></label></td><td><label class="field"><span>Tratamiento</span><select id="nombreProcedimiento" name="nombreProcedimiento" aria-label="Tratamiento"><option value="Curación">Curación</option><option value="Extracción">Extracción</option><option value="Ortodoncia con brackets">Ortodoncia con brackets</option></select></label></td><td><label class="field"><span>Cantidad</span><input type="number" data-sin-vinculo="true" aria-label="Cantidad" placeholder="1"></label></td></tr><tr><td><label class="field"><span>Pieza</span><input type="text" name="piezaDental" aria-label="Pieza" placeholder="[Pieza]"></label></td><td><label class="field"><span>Tratamiento</span><select name="nombreProcedimiento" aria-label="Tratamiento"><option value="Extracción">Extracción</option><option value="Curación">Curación</option><option value="Ortodoncia con brackets">Ortodoncia con brackets</option></select></label></td><td><label class="field"><span>Cantidad</span><input type="number" data-sin-vinculo="true" aria-label="Cantidad" placeholder="1"></label></td></tr><tr><td><label class="field"><span>Pieza</span><input type="text" name="piezaDental" aria-label="Pieza" placeholder="[Pieza]"></label></td><td><label class="field"><span>Tratamiento</span><select name="nombreProcedimiento" aria-label="Tratamiento"><option value="Ortodoncia con brackets">Ortodoncia con brackets</option><option value="Curación">Curación</option><option value="Extracción">Extracción</option></select></label></td><td><label class="field"><span>Cantidad</span><input type="number" data-sin-vinculo="true" aria-label="Cantidad" placeholder="1"></label></td></tr></tbody></table></div>
<label class="field"><span>Sesiones o controles previstos</span><input type="number" id="numeroSesionesEstimadas" name="numeroSesionesEstimadas" aria-label="Sesiones o controles previstos" value="<%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getNumeroSesionesEstimadas()), "number") %>" placeholder="[—]"></label>
<label class="field"><span>Observaciones</span><textarea data-sin-vinculo="true" aria-label="Observaciones" placeholder="[—]"></textarea></label>
<h2>Solo para ortodoncia con brackets</h2>
<label class="field"><span>Tipo de aparatología</span><select data-sin-vinculo="true" aria-label="Tipo de aparatología"><option value="">[—]</option></select></label>
<label class="field"><span>Objetivos</span><input type="text" data-sin-vinculo="true" aria-label="Objetivos" placeholder="[—]"></label>
<h2>Fases previstas</h2>
<div class="table-wrap"><table><thead><tr><th scope="col">Fase</th><th scope="col">Descripción</th><th scope="col">Duración est.</th></tr></thead><tbody><tr class="example"><td>Fase 1</td><td>[—]</td><td>[—]</td></tr></tbody></table></div>
<label class="option"><input type="checkbox" id="requiereLaboratorioAditamento" name="requiereLaboratorioAditamento" value="true"<%= Boolean.TRUE.equals((b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getRequiereLaboratorioAditamento())) ? " checked" : "" %>> Requiere laboratorio o aditamentos especiales</label>
<div class="actions"><button type="submit" class="button" name="_accion" value="registrarPlanTratamiento" formaction="<%= request.getContextPath() %>/PlanTratamientoServlet" formmethod="post">Continuar al presupuesto</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
