<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String estadoVista = (String) request.getAttribute("estadoVista"); if (estadoVista == null) estadoVista = request.getParameter("vista"); %>
<% String marcoPortal = "confirmacion".equals(estadoVista) ? "1.6" : "1.3"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar derivación · Smylive</title>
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
<% if ("confirmacion".equals(estadoVista)) { %>
<%
pe.com.smylive.bean.DerivacionBean b_DerivacionBean = dato(request.getAttribute("DerivacionBean"), pe.com.smylive.bean.DerivacionBean.class);
pe.com.smylive.bean.EspecialistaBean b_EspecialistaBean = dato(request.getAttribute("EspecialistaBean"), pe.com.smylive.bean.EspecialistaBean.class);
pe.com.smylive.bean.PacienteBean b_PacienteBean = dato(request.getAttribute("PacienteBean"), pe.com.smylive.bean.PacienteBean.class);
%>
<h1>Confirmar y registrar derivación</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/DerivacionServlet">
<input type="hidden" name="_pantalla" value="registrarDerivacion~confirmacion">
<input type="hidden" id="idPaciente" name="idPaciente" aria-label="Valor" value="<%= valorInput((b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getIdPaciente()), "hidden") %>">
<input type="hidden" id="idEspecialistaDestino" name="idEspecialistaDestino" aria-label="Valor" value="<%= valorInput((b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getIdEspecialistaDestino()), "hidden") %>">
<input type="hidden" id="motivoDerivacion" name="motivoDerivacion" aria-label="Valor" value="<%= valorInput((b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getMotivoDerivacion()), "hidden") %>">
<p class="readout"><strong>Paciente:</strong> <%= mostrar("María Torres Quispe", (b_PacienteBean == null ? null : (Object) b_PacienteBean.getNombres()), (b_PacienteBean == null ? null : (Object) b_PacienteBean.getApellidos())) %></p>
<p class="readout"><strong>Especialista:</strong> <%= mostrar("Especialista Ejemplo A", (b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getNombres()), (b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getApellidos())) %></p>
<p class="readout"><strong>Motivo:</strong> <%= mostrar("[—]", (b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getMotivoDerivacion())) %></p>
<p class="readout"><strong>Estudio radiográfico:</strong> 1 adjunto</p>
<p class="note">Datos de contacto: omitidos</p>
<p class="note">¿Confirmar el registro de la derivación?</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/DerivacionServlet" formmethod="post">Confirmar</button><a class="button secondary" href="<%= request.getContextPath() %>/registrarDerivacion.jsp">Cancelar</a></div>
<% if (request.getAttribute("mensajeVista") == null) { %><p class="status example">Derivación registrada · Orden N° [auto]</p><% } %>
</form>
<% } else { %>
<%
pe.com.smylive.bean.DerivacionBean b_DerivacionBean = dato(request.getAttribute("DerivacionBean"), pe.com.smylive.bean.DerivacionBean.class);
pe.com.smylive.bean.EspecialistaBean b_EspecialistaBean = dato(request.getAttribute("EspecialistaBean"), pe.com.smylive.bean.EspecialistaBean.class);
pe.com.smylive.bean.PacienteBean b_PacienteBean = dato(request.getAttribute("PacienteBean"), pe.com.smylive.bean.PacienteBean.class);
%>
<h1>Registrar derivación</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/DerivacionServlet">
<input type="hidden" name="_pantalla" value="registrarDerivacion">
<p class="readout"><strong>Paciente:</strong> <%= mostrar("María Torres Quispe", (b_PacienteBean == null ? null : (Object) b_PacienteBean.getNombres()), (b_PacienteBean == null ? null : (Object) b_PacienteBean.getApellidos())) %></p>
<p class="readout"><strong>Especialista:</strong> <%= mostrar("Especialista Ejemplo A", (b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getNombres()), (b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getApellidos())) %></p>
<p class="readout"><strong>Motivo:</strong> <%= mostrar("El que se registro en la pantalla 1", (b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getMotivoDerivacion())) %></p>
<p class="readout"><strong>Teléfono y dirección:</strong> Datos de contacto omitidos</p>
<img width="32" height="24" src="<%= request.getContextPath() %>/assets/prototipo-derivacion.png" alt="Datos de contacto omitidos">
<p class="readout"><strong>N° de orden:</strong> <%= mostrar("El que se genera al registrar", (b_DerivacionBean == null ? null : (Object) b_DerivacionBean.getCodigoDerivacion())) %></p>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/registrarEstudioRadiografico.jsp">Continuar con el estudio radiográfico</a></div>
</form>
<% } %>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
