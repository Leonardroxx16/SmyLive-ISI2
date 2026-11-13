<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String estadoVista = (String) request.getAttribute("estadoVista"); if (estadoVista == null) estadoVista = request.getParameter("vista"); %>
<% String marcoPortal = "historia".equals(estadoVista) ? "6.4" : "1.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Adjuntar estudio radiográfico (odontóloga) · Smylive</title>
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
<% if ("historia".equals(estadoVista)) { %>
<%
pe.com.smylive.bean.EstudioRadiograficoBean b_EstudioRadiograficoBean = dato(request.getAttribute("EstudioRadiograficoBean"), pe.com.smylive.bean.EstudioRadiograficoBean.class);
%>
<h1>Adjuntar estudio y guardar</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HistoriaClinicaServlet" enctype="multipart/form-data">
<input type="hidden" name="_pantalla" value="adjuntarEstudioRadiografico~historia">
<fieldset><legend>Modalidad del estudio</legend><label class="option"><input type="radio" data-local-radio="local-0-0" value="Digital"> Digital</label><label class="option"><input type="radio" data-local-radio="local-0-0" value="Física (traída por el paciente)"> Física (traída por el paciente)</label></fieldset>
<label class="field"><span>Adjuntar estudio radiográfico o diagnóstico</span><input type="file" id="nombreArchivo" name="nombreArchivo" aria-label="Adjuntar estudio radiográfico o diagnóstico" accept=".pdf,.png,.jpg,.jpeg,.dcm"></label>
<p class="note">¿Guardar los cambios en la historia clínica?</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/HistoriaClinicaServlet" formmethod="post">Confirmar</button><a class="button secondary" href="<%= request.getContextPath() %>/mostrarHistoriaClinica.jsp">Cancelar</a></div>
<% if (request.getAttribute("mensajeVista") == null) { %><p class="status example">Historia clínica actualizada</p><% } %>
</form>
<% } else { %>
<%
pe.com.smylive.bean.DerivacionBean b_DerivacionBean = dato(request.getAttribute("DerivacionBean"), pe.com.smylive.bean.DerivacionBean.class);
%>
<h1>Adjuntar estudio radiográfico (odontóloga)</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/EstudioRadiograficoServlet">
<input type="hidden" name="_pantalla" value="adjuntarEstudioRadiografico">
<p class="readout"><strong>Orden N°:</strong> <%= mostrar("[auto] · María Torres Quispe", (b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getCodigoDerivacion())) %></p>
<h2>Estudios asociados a la orden</h2>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/registrarEstudioRadiografico.jsp">+</a></div>
<div class="table-wrap"><table><thead><tr><th scope="col"></th><th scope="col"></th><th scope="col"></th></tr></thead><tbody><% Object filas1 = request.getAttribute("estudios"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.EstudioRadiograficoBean item = dato(fila1, pe.com.smylive.bean.EstudioRadiograficoBean.class); if (item != null) { %><tr><td><%= mostrar("", item.getNombreArchivo()) %></td><td><%= mostrar("", item.getTipoEstudio()) %></td><td><button class="button secondary" type="button" disabled>Ver</button></td></tr><% } } } else { %><tr class="example"><td>estudio_ejemplo.jpg</td><td>Digital</td><td><button class="button secondary" type="button" disabled>Ver</button></td></tr><% } %></tbody></table></div>
<p class="note">Visible para: odontóloga y especialista externo</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/EstudioRadiograficoServlet" formmethod="post">Guardar estudios</button></div>
</form>
<% } %>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
