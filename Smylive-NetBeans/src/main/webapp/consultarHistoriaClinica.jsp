<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "6.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Buscar / Consultar historia clínica · Smylive</title>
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

%>
<h1>Buscar / Consultar historia clínica</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HistoriaClinicaServlet">
<input type="hidden" name="_pantalla" value="consultarHistoriaClinica">
<label class="field"><span>Nombre o documento del paciente</span><input type="text" data-sin-vinculo="true" aria-label="Nombre o documento del paciente" placeholder="Torres"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doGet" formaction="<%= request.getContextPath() %>/HistoriaClinicaServlet" formmethod="get">Buscar</button></div>
<h2>Coincidencias</h2>
<div class="table-wrap"><table><thead><tr><th scope="col"></th><th scope="col"></th></tr></thead><tbody><% Object filas1 = request.getAttribute("historias"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.HistoriaClinicaBean item = dato(fila1, pe.com.smylive.bean.HistoriaClinicaBean.class); if (item != null) { %><tr><td><%= mostrar("", item.getNombrePaciente()) %></td><td><%= mostrar("", item.getEstado()) %></td></tr><% } } } else { %><tr class="example"><td>María Torres Quispe</td><td>Historia activa</td></tr><tr class="example"><td>[Paciente sin historia]</td><td>Aperturar historia</td></tr><% } %></tbody></table></div>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/aperturarHistoriaClinica.jsp">Aperturar historia</a><a class="button secondary" href="<%= request.getContextPath() %>/mostrarHistoriaClinica.jsp">Abrir historia clínica</a></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
