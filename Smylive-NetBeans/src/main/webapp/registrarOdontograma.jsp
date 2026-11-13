<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "3.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Diagnosticar caso clínico y odontograma inicial · Smylive</title>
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
pe.com.smylive.bean.OdontogramaBean b_OdontogramaBean = dato(request.getAttribute("OdontogramaBean"), pe.com.smylive.bean.OdontogramaBean.class);
pe.com.smylive.bean.PacienteBean b_PacienteBean = dato(request.getAttribute("PacienteBean"), pe.com.smylive.bean.PacienteBean.class);
pe.com.smylive.bean.PlanTratamientoBean b_PlanTratamientoBean = dato(request.getAttribute("PlanTratamientoBean"), pe.com.smylive.bean.PlanTratamientoBean.class);
%>
<h1>Diagnosticar caso clínico y odontograma inicial</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/OdontogramaServlet">
<input type="hidden" name="_pantalla" value="registrarOdontograma">
<p class="readout"><%= mostrar("María Torres Quispe", (b_PacienteBean == null ? null : (Object) b_PacienteBean.getNombres()), (b_PacienteBean == null ? null : (Object) b_PacienteBean.getApellidos())) %></p>
<label class="field"><span>Diagnóstico clínico</span><textarea id="diagnosticoCasoClinico" name="diagnosticoCasoClinico" aria-label="Diagnóstico clínico" placeholder="[Diagnóstico registrado por la odontóloga]"><%= valorInput((b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getDiagnosticoCasoClinico()), "textarea") %></textarea></label>
<h2>Odontograma inicial</h2>
<div class="teeth-wrap"><div class="teeth"><span>Arcada superior</span><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 18" aria-pressed="false" value="18"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 17" aria-pressed="false" value="17"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 16" aria-pressed="false" value="16"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 15" aria-pressed="false" value="15"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 14" aria-pressed="false" value="14"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 13" aria-pressed="false" value="13"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 12" aria-pressed="false" value="12"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 11" aria-pressed="false" value="11"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 21" aria-pressed="false" value="21"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 22" aria-pressed="false" value="22"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 23" aria-pressed="false" value="23"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 24" aria-pressed="false" value="24"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 25" aria-pressed="false" value="25"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 26" aria-pressed="false" value="26"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 27" aria-pressed="false" value="27"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 28" aria-pressed="false" value="28"></button><span>Arcada inferior</span><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 48" aria-pressed="false" value="48"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 47" aria-pressed="false" value="47"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 46" aria-pressed="false" value="46"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 45" aria-pressed="false" value="45"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 44" aria-pressed="false" value="44"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 43" aria-pressed="false" value="43"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 42" aria-pressed="false" value="42"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 41" aria-pressed="false" value="41"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 31" aria-pressed="false" value="31"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 32" aria-pressed="false" value="32"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 33" aria-pressed="false" value="33"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 34" aria-pressed="false" value="34"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 35" aria-pressed="false" value="35"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 36" aria-pressed="false" value="36"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 37" aria-pressed="false" value="37"></button><button type="button" class="tooth" data-ui="tooth" aria-label="Pieza 38" aria-pressed="false" value="38"></button></div></div>
<button type="button" class="button secondary" data-ui="odontograma">+</button>
<label class="field"><span>Pieza</span><input type="text" id="piezaDental" name="piezaDental" aria-label="Pieza" value="<%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getPiezaDental()), "text") %>" placeholder="[seleccionada]"></label>
<label class="field"><span>Condición o procedimiento previsto</span><input type="text" id="hallazgosDentales" name="hallazgosDentales" aria-label="Condición o procedimiento previsto" value="<%= valorInput((b_OdontogramaBean == null ? null : (Object) b_OdontogramaBean.getHallazgosDentales()), "text") %>" placeholder="[—]"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="registrarOdontogramaInicial" formaction="<%= request.getContextPath() %>/OdontogramaServlet" formmethod="post">Guardar diagnóstico</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
