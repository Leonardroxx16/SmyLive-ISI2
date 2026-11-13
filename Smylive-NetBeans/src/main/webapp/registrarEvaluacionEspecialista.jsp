<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "1.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar evaluación de especialista externo · Smylive</title>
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
pe.com.smylive.bean.DerivacionBean b_DerivacionBean = dato(request.getAttribute("DerivacionBean"), pe.com.smylive.bean.DerivacionBean.class);
pe.com.smylive.bean.PacienteBean b_PacienteBean = dato(request.getAttribute("PacienteBean"), pe.com.smylive.bean.PacienteBean.class);
%>
<h1>Registrar evaluación de especialista externo</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/EvaluacionEspecialistaServlet">
<input type="hidden" name="_pantalla" value="registrarEvaluacionEspecialista">
<label class="field"><span>Paciente</span><input type="number" id="idPaciente" name="idPaciente" aria-label="Paciente" value="<%= valorInput((b_PacienteBean == null ? null : (Object) b_PacienteBean.getIdPaciente()), "number") %>" placeholder="María Torres Quispe"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="buscarPacientePorDni" formaction="<%= request.getContextPath() %>/PacienteServlet" formmethod="get">Buscar</button></div>
<label class="field"><span>Motivo de la evaluación</span><textarea id="motivoDerivacion" name="motivoDerivacion" aria-label="Motivo de la evaluación" placeholder="Motivo indicado por la odontóloga"><%= valorInput((b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getMotivoDerivacion()), "textarea") %></textarea></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/EvaluacionEspecialistaServlet" formmethod="post">Elegir especialista</button></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
