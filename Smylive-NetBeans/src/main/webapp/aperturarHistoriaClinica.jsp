<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "6.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Aperturar historia clínica digital · Smylive</title>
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
pe.com.smylive.bean.HistoriaClinicaBean b_HistoriaClinicaBean = dato(request.getAttribute("HistoriaClinicaBean"), pe.com.smylive.bean.HistoriaClinicaBean.class);
%>
<h1>Aperturar historia clínica digital</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HistoriaClinicaServlet">
<input type="hidden" name="_pantalla" value="aperturarHistoriaClinica">
<label class="field"><span>Nombres y apellidos</span><input type="text" id="nombrePaciente" name="nombrePaciente" aria-label="Nombres y apellidos" value="<%= valorInput((b_HistoriaClinicaBean == null ? null : (Object) b_HistoriaClinicaBean.getNombrePaciente()), "text") %>" placeholder="[—]"></label>
<label class="field"><span>Documento de identidad</span><input type="text" id="dniPaciente" name="dniPaciente" aria-label="Documento de identidad" value="<%= valorInput((b_HistoriaClinicaBean == null ? null : (Object) b_HistoriaClinicaBean.getDniPaciente()), "text") %>" placeholder="[—]"></label>
<label class="field"><span>Contacto (teléfono y dirección)</span><input type="text" data-sin-vinculo="true" aria-label="Contacto (teléfono y dirección)" placeholder="[—]"></label>
<label class="field"><span>Antecedentes médicos</span><textarea data-sin-vinculo="true" aria-label="Antecedentes médicos" placeholder="[—]"></textarea></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/HistoriaClinicaServlet" formmethod="post">Crear historia clínica</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
