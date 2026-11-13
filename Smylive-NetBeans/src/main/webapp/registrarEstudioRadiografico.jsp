<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "1.4"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar / adjuntar estudio radiográfico · Smylive</title>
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
%>
<h1>Registrar / adjuntar estudio radiográfico</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/EstudioRadiograficoServlet" enctype="multipart/form-data">
<input type="hidden" name="_pantalla" value="registrarEstudioRadiografico">
<fieldset><legend>Modalidad del estudio</legend><label class="option"><input type="radio" data-local-radio="local-0-0" value="Digital (recibida por correo)"> Digital (recibida por correo)</label><label class="option"><input type="radio" data-local-radio="local-0-0" value="Física (traída por el paciente)"> Física (traída por el paciente)</label></fieldset>
<label class="field"><span>Adjuntar archivo del estudio</span><input type="file" id="archivoDigital" name="archivoDigital" aria-label="Adjuntar archivo del estudio" accept=".pdf,.png,.jpg,.jpeg,.dcm"></label>
<h2>Solo si la modalidad es física</h2>
<label class="field"><span>Fecha de recepción</span><input type="date" data-sin-vinculo="true" aria-label="Fecha de recepción"></label>
<label class="field"><span>Centro de origen</span><input type="text" data-sin-vinculo="true" aria-label="Centro de origen" placeholder="Centro externo"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/EstudioRadiograficoServlet" formmethod="post">Adjuntar estudio</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
