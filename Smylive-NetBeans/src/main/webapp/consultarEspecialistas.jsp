<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "1.2"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Catálogo de especialistas autorizados · Smylive</title>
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
pe.com.smylive.bean.EspecialistaBean b_EspecialistaBean = dato(request.getAttribute("EspecialistaBean"), pe.com.smylive.bean.EspecialistaBean.class);
%>
<h1>Catálogo de especialistas autorizados</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/EspecialistaServlet">
<input type="hidden" name="_pantalla" value="consultarEspecialistas">
<label class="field"><span>Especialidad</span><select id="especialidad" name="especialidad" aria-label="Especialidad"><option value="Todas"<%= "Todas".equals(String.valueOf((b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getEspecialidad()))) ? " selected" : "" %>>Todas</option></select></label>
<div class="table-wrap"><table><thead><tr><th scope="col">Nombre</th><th scope="col">Especialidad</th><th scope="col">Clínica de procedencia</th><th scope="col"></th></tr></thead><tbody><% Object filas1 = request.getAttribute("especialistas"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.EspecialistaBean item = dato(fila1, pe.com.smylive.bean.EspecialistaBean.class); if (item != null) { %><tr><td><%= mostrar("", item.getNombres(), item.getApellidos()) %></td><td><%= mostrar("", item.getEspecialidad()) %></td><td><%= mostrar("", item.getInstitucionOrigen()) %></td><td><a class="button secondary" href="<%= request.getContextPath() %>/registrarDerivacion.jsp?idEspecialistaDestino=<%= item.getIdPersonalMedico() %>">Seleccionar</a></td></tr><% } } } else { %><tr class="example"><td>Especialista Ejemplo A</td><td>[—]</td><td></td><td><a class="button secondary" href="<%= request.getContextPath() %>/registrarDerivacion.jsp">Seleccionar</a></td></tr><tr class="example"><td>Especialista Ejemplo B</td><td>[—]</td><td></td><td><a class="button secondary" href="<%= request.getContextPath() %>/registrarDerivacion.jsp">Seleccionar</a></td></tr><% } %></tbody></table></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
