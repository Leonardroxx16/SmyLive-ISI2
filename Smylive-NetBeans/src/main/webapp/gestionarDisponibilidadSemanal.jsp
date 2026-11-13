<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String estadoVista = (String) request.getAttribute("estadoVista"); if (estadoVista == null) estadoVista = request.getParameter("vista"); %>
<% String marcoPortal = "externo".equals(estadoVista) ? "7.3" : "matriz".equals(estadoVista) ? "8.3" : "8.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Programar agenda de atención · Smylive</title>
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
<% if ("externo".equals(estadoVista)) { %>
<%
pe.com.smylive.bean.EspecialistaBean b_EspecialistaBean = dato(request.getAttribute("EspecialistaBean"), pe.com.smylive.bean.EspecialistaBean.class);
pe.com.smylive.bean.HorarioBean b_HorarioBean = dato(request.getAttribute("HorarioBean"), pe.com.smylive.bean.HorarioBean.class);
%>
<h1>Agenda del especialista externo</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HorarioServlet">
<input type="hidden" name="_pantalla" value="gestionarDisponibilidadSemanal~externo">
<label class="field"><span>Especialista externo [catálogo]</span><select id="idPersonalMedico" name="idPersonalMedico" aria-label="Especialista externo [catálogo]"><option value="">[Seleccionar]</option><% Object opciones1 = request.getAttribute("especialistas"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.EspecialistaBean opcion1 = dato(fila, pe.com.smylive.bean.EspecialistaBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdPersonalMedico()) %>"<%= java.util.Objects.equals((b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getIdPersonalMedico()), opcion1.getIdPersonalMedico()) ? " selected" : "" %>><%= mostrar("", opcion1.getNombres(), opcion1.getApellidos()) %></option><% } } } else { %><% if ((b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getIdPersonalMedico()) != null && !Integer.valueOf(0).equals((b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getIdPersonalMedico()))) { %><option value="<%= valorInput((b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getIdPersonalMedico()), "select") %>" selected><%= valorInput((b_EspecialistaBean == null ? null : (Object) b_EspecialistaBean.getIdPersonalMedico()), "select") %></option><% } %><% } %></select></label>
<label class="field"><span>Fecha y hora coordinadas</span><input type="date" id="fecha" name="fecha" aria-label="Fecha y hora coordinadas" value="<%= valorInput((b_HorarioBean == null ? null : (Object) b_HorarioBean.getFecha()), "date") %>"></label>
<label class="field"><input type="time" id="horaInicio" name="horaInicio" aria-label="Valor" value="<%= valorInput((b_HorarioBean == null ? null : (Object) b_HorarioBean.getHoraInicio()), "time") %>"></label>
<p class="note">La disponibilidad se coordina caso por caso</p>
<div class="actions"><button type="submit" class="button" name="_accion" value="doPost" formaction="<%= request.getContextPath() %>/HorarioServlet" formmethod="post">Registrar agenda del especialista</button></div>
</form>
<% } else if ("matriz".equals(estadoVista)) { %>
<%

%>
<h1>Matriz general de turnos de la clínica</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HorarioServlet">
<input type="hidden" name="_pantalla" value="gestionarDisponibilidadSemanal~matriz">
<div class="table-wrap"><table><thead><tr><th scope="col"></th><th scope="col">Lun</th><th scope="col">Mar</th><th scope="col">Mié</th><th scope="col">Jue</th><th scope="col">Vie</th></tr></thead><tbody><tr class="example"><td>09:00</td><td>Odont.</td><td>Odont.</td><td>Odont.</td><td>—</td><td>Odont.</td></tr><tr class="example"><td>10:30</td><td>Odont.</td><td>Odont.</td><td>Odont.</td><td>—</td><td>Odont.</td></tr><tr class="example"><td>12:00</td><td>Odont.</td><td>—</td><td>Odont.</td><td>—</td><td>—</td></tr></tbody></table></div>
<p class="note">Odont. = turno de la odontóloga · — = sin atención</p>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/modificarHorario.jsp">Modificar o bloquear turnos</a></div>
</form>
<% } else { %>
<%
pe.com.smylive.bean.ProfesionalBean b_ProfesionalBean = dato(request.getAttribute("ProfesionalBean"), pe.com.smylive.bean.ProfesionalBean.class);
pe.com.smylive.bean.horarios.HorarioBean b_horarios_HorarioBean = dato(request.getAttribute("horarios_HorarioBean"), pe.com.smylive.bean.horarios.HorarioBean.class);
%>
<h1>Programar agenda de atención</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HorarioServlet">
<input type="hidden" name="_pantalla" value="gestionarDisponibilidadSemanal">
<label class="field"><span>Profesional</span><select id="idProfesional" name="idProfesional" aria-label="Profesional"><option value="">[Odontóloga]</option><% Object opciones1 = request.getAttribute("profesionales"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.ProfesionalBean opcion1 = dato(fila, pe.com.smylive.bean.ProfesionalBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdProfesional()) %>"<%= java.util.Objects.equals((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getIdProfesional()), opcion1.getIdProfesional()) ? " selected" : "" %>><%= mostrar("", opcion1.getNombres()) %></option><% } } } else { %><% if ((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getIdProfesional()) != null && !Integer.valueOf(0).equals((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getIdProfesional()))) { %><option value="<%= valorInput((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getIdProfesional()), "select") %>" selected><%= valorInput((b_horarios_HorarioBean == null ? null : (Object) b_horarios_HorarioBean.getIdProfesional()), "select") %></option><% } %><% } %></select></label>
<div class="table-wrap"><table><thead><tr><th scope="col">Día</th><th scope="col">Inicio</th><th scope="col">Fin</th><th scope="col">Activo</th></tr></thead><tbody data-editable><tr><td>Lunes</td><td><label class="field"><span>Inicio</span><input type="time" id="horaInicio" name="horaInicio" aria-label="Inicio"></label></td><td><label class="field"><span>Fin</span><input type="time" id="horaFin" name="horaFin" aria-label="Fin"></label></td><td><label class="option"><input type="checkbox" id="activo" name="activo" value="true"> Activo</label></td></tr><tr><td>Martes</td><td><label class="field"><span>Inicio</span><input type="time" name="horaInicio" aria-label="Inicio"></label></td><td><label class="field"><span>Fin</span><input type="time" name="horaFin" aria-label="Fin"></label></td><td><label class="option"><input type="checkbox" name="activo" value="true"> Activo</label></td></tr><tr><td>Miércoles</td><td><label class="field"><span>Inicio</span><input type="time" name="horaInicio" aria-label="Inicio"></label></td><td><label class="field"><span>Fin</span><input type="time" name="horaFin" aria-label="Fin"></label></td><td><label class="option"><input type="checkbox" name="activo" value="true"> Activo</label></td></tr><tr><td>Jueves</td><td><label class="field"><span>Inicio</span><input type="time" name="horaInicio" aria-label="Inicio"></label></td><td><label class="field"><span>Fin</span><input type="time" name="horaFin" aria-label="Fin"></label></td><td><label class="option"><input type="checkbox" name="activo" value="true"> Activo</label></td></tr></tbody></table></div>
<div class="actions"><button type="submit" class="button" name="_accion" value="programarAgenda" formaction="<%= request.getContextPath() %>/HorarioServlet" formmethod="post">Guardar disponibilidad</button></div>
</form>
<% } %>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
