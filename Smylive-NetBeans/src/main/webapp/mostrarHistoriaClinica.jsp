<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "6.3"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Historia clínica del paciente · Smylive</title>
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
pe.com.smylive.bean.EstudioRadiograficoBean b_EstudioRadiograficoBean = dato(request.getAttribute("EstudioRadiograficoBean"), pe.com.smylive.bean.EstudioRadiograficoBean.class);
pe.com.smylive.bean.HistoriaClinicaBean b_HistoriaClinicaBean = dato(request.getAttribute("HistoriaClinicaBean"), pe.com.smylive.bean.HistoriaClinicaBean.class);
pe.com.smylive.bean.OdontogramaBean b_OdontogramaBean = dato(request.getAttribute("OdontogramaBean"), pe.com.smylive.bean.OdontogramaBean.class);
pe.com.smylive.bean.PlanTratamientoBean b_PlanTratamientoBean = dato(request.getAttribute("PlanTratamientoBean"), pe.com.smylive.bean.PlanTratamientoBean.class);
pe.com.smylive.bean.SesionClinicaBean b_SesionClinicaBean = dato(request.getAttribute("SesionClinicaBean"), pe.com.smylive.bean.SesionClinicaBean.class);
%>
<h1>Historia clínica del paciente</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HistoriaClinicaServlet">
<input type="hidden" name="_pantalla" value="mostrarHistoriaClinica">
<p class="readout"><%= mostrar("María Torres Quispe", (b_HistoriaClinicaBean == null ? null : (Object) b_HistoriaClinicaBean.getNombrePaciente())) %></p>
<div><div class="tabs" role="tablist"><button type="button" role="tab" id="pestana-0" aria-controls="panel-0" aria-selected="true" data-ui="tab">Filiación</button><button type="button" role="tab" id="pestana-1" aria-controls="panel-1" aria-selected="false" data-ui="tab">Antecedentes</button><button type="button" role="tab" id="pestana-2" aria-controls="panel-2" aria-selected="false" data-ui="tab">Planes</button><button type="button" role="tab" id="pestana-3" aria-controls="panel-3" aria-selected="false" data-ui="tab">Notas</button><button type="button" role="tab" id="pestana-4" aria-controls="panel-4" aria-selected="false" data-ui="tab">Estudios</button><button type="button" role="tab" id="pestana-5" aria-controls="panel-5" aria-selected="false" data-ui="tab">Odontograma</button></div><div role="tabpanel" id="panel-0" aria-labelledby="pestana-0"><%= mostrar("", (b_HistoriaClinicaBean == null ? null : (Object) b_HistoriaClinicaBean.getNombrePaciente()), (b_HistoriaClinicaBean == null ? null : (Object) b_HistoriaClinicaBean.getDniPaciente())) %></div><div role="tabpanel" id="panel-1" aria-labelledby="pestana-1" hidden></div><div role="tabpanel" id="panel-2" aria-labelledby="pestana-2" hidden><%= mostrar("", (b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getCodigoPlan()), (b_PlanTratamientoBean == null ? null : (Object) b_PlanTratamientoBean.getEstadoPlan())) %></div><div role="tabpanel" id="panel-3" aria-labelledby="pestana-3" hidden><%= mostrar("", (b_SesionClinicaBean == null ? null : (Object) b_SesionClinicaBean.getEvolucionClinica())) %></div><div role="tabpanel" id="panel-4" aria-labelledby="pestana-4" hidden><%= mostrar("", (b_EstudioRadiograficoBean == null ? null : (Object) b_EstudioRadiograficoBean.getNombreArchivo())) %></div><div role="tabpanel" id="panel-5" aria-labelledby="pestana-5" hidden><%= mostrar("", (b_OdontogramaBean == null ? null : (Object) b_OdontogramaBean.getHallazgosDentales())) %></div></div>
<div class="table-wrap"><table><thead><tr><th scope="col"></th><th scope="col"></th></tr></thead><tbody><tr class="example"><td>[fecha]</td><td>Nota de evolución</td></tr><tr class="example"><td>[fecha]</td><td>Plan de tratamiento (Propuesto)</td></tr><tr class="example"><td>[fecha]</td><td>Estudio adjunto</td></tr></tbody></table></div>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/registrarSesionClinica.jsp">Registrar evolución clínica</a><button type="button" class="button secondary" data-ui="print">Imprimir ficha</button></div>
</form>
<nav class="portal-next" aria-label="Accesos relacionados"><a class="portal-next-link" href="<%= request.getContextPath() %>/registrarSesionClinica.jsp">Ir a Registrar Evolución <span aria-hidden="true">→</span></a><a class="portal-next-link" href="<%= request.getContextPath() %>/adjuntarEstudioRadiografico.jsp?vista=historia">Adjuntar Radiografía <span aria-hidden="true">→</span></a></nav>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
