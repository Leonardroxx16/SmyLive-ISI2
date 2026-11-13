<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String estadoVista = (String) request.getAttribute("estadoVista"); if (estadoVista == null) estadoVista = request.getParameter("vista"); %>
<% String marcoPortal = "confirmacion".equals(estadoVista) ? "8.2" : "8.5"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Modificar o bloquear turno · Smylive</title>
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
pe.com.smylive.bean.BloqueoHorarioBean b_BloqueoHorarioBean = dato(request.getAttribute("BloqueoHorarioBean"), pe.com.smylive.bean.BloqueoHorarioBean.class);
pe.com.smylive.bean.horarios.HorarioBean b_horarios_HorarioBean = dato(request.getAttribute("horarios_HorarioBean"), pe.com.smylive.bean.horarios.HorarioBean.class);
%>
<h1>Verificación de citas y confirmación</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HorarioServlet">
<input type="hidden" name="_pantalla" value="modificarHorario~confirmacion">
<input type="hidden" id="motivo" name="motivo" aria-label="Valor" value="<%= valorInput((b_BloqueoHorarioBean == null ? null : (Object) b_BloqueoHorarioBean.getMotivo()), "hidden") %>">
<input type="hidden" id="horaInicio" name="horaInicio" aria-label="Valor" value="<%= valorInput((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getHoraInicio()), "hidden") %>">
<input type="hidden" id="horaFin" name="horaFin" aria-label="Valor" value="<%= valorInput((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getHoraFin()), "hidden") %>">
<h2>Citas ya agendadas en el bloque</h2>
<div class="table-wrap"><table><thead><tr><th scope="col">Paciente</th><th scope="col">Hora</th></tr></thead><tbody><% Object filas1 = request.getAttribute("citasAfectadas"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.CitaBean item = dato(fila1, pe.com.smylive.bean.CitaBean.class); if (item != null) { %><tr><td><% pe.com.smylive.bean.PacienteBean asociado1 = dato(asociado(request.getAttribute("pacientesPorId"), item.getIdPaciente()), pe.com.smylive.bean.PacienteBean.class); %><%= asociado1 == null ? "" : mostrar("", asociado1.getNombres(), asociado1.getApellidos()) %></td><td><%= mostrar("", item.getHoraCita()) %></td></tr><% } } } else { %><tr class="example"><td>María Torres</td><td>10:30</td></tr><tr class="example"><td>Jorge Peña</td><td>11:30</td></tr><% } %></tbody></table></div>
<p class="note">2 citas afectadas: se notificará a recepción y a los pacientes.</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="modificarHorario" formaction="<%= request.getContextPath() %>/HorarioServlet" formmethod="post">Aplicar cambio y notificar</button><a class="button secondary" href="<%= request.getContextPath() %>/modificarHorario.jsp">Cancelar</a></div>
</form>
<% } else { %>
<%
pe.com.smylive.bean.BloqueoHorarioBean b_BloqueoHorarioBean = dato(request.getAttribute("BloqueoHorarioBean"), pe.com.smylive.bean.BloqueoHorarioBean.class);
pe.com.smylive.bean.horarios.HorarioBean b_horarios_HorarioBean = dato(request.getAttribute("horarios_HorarioBean"), pe.com.smylive.bean.horarios.HorarioBean.class);
%>
<h1>Modificar o bloquear turno</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HorarioServlet">
<input type="hidden" name="_pantalla" value="modificarHorario">
<p class="readout"><strong>Turno seleccionado:</strong> <%= mostrar("Miércoles · 10:30 – 12:00", (b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getFecha()), (b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getHoraInicio()), (b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getHoraFin())) %></p>
<fieldset><legend></legend><label class="option"><input type="radio" data-local-radio="local-0-0" value="Modificar turno"> Modificar turno</label><label class="option"><input type="radio" data-local-radio="local-0-0" value="Bloquear turno"> Bloquear turno</label></fieldset>
<label class="field"><span>Motivo</span><select id="motivo" name="motivo" aria-label="Motivo"><option value="Emergencia"<%= "Emergencia".equals(String.valueOf((b_BloqueoHorarioBean == null ? null : (Object) b_BloqueoHorarioBean.getMotivo()))) ? " selected" : "" %>>Emergencia</option><option value="Permiso"<%= "Permiso".equals(String.valueOf((b_BloqueoHorarioBean == null ? null : (Object) b_BloqueoHorarioBean.getMotivo()))) ? " selected" : "" %>>Permiso</option></select></label>
<label class="field"><span>Nuevo horario (si modifica)</span><input type="time" id="horaInicio" name="horaInicio" aria-label="Nuevo horario (si modifica)" value="<%= valorInput((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getHoraInicio()), "time") %>"></label>
<label class="field"><input type="time" id="horaFin" name="horaFin" aria-label="Valor" value="<%= valorInput((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getHoraFin()), "time") %>"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="modificarHorario" formaction="<%= request.getContextPath() %>/HorarioServlet" formmethod="post">Verificar citas del bloque</button></div>
</form>
<% } %>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
