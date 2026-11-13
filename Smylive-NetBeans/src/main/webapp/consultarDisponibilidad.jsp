<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "7.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Calendario de disponibilidad clínica · Smylive</title>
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
pe.com.smylive.bean.DetallePlanTratamientoBean b_DetallePlanTratamientoBean = dato(request.getAttribute("DetallePlanTratamientoBean"), pe.com.smylive.bean.DetallePlanTratamientoBean.class);
pe.com.smylive.bean.HorarioBean b_HorarioBean = dato(request.getAttribute("HorarioBean"), pe.com.smylive.bean.HorarioBean.class);
%>
<h1>Calendario de disponibilidad clínica</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/HorarioServlet">
<input type="hidden" name="_pantalla" value="consultarDisponibilidad">
<label class="field"><span>Especialista</span><select id="idProfesional" name="idProfesional" aria-label="Especialista"><option value="">[Especialista]</option><% Object opciones1 = request.getAttribute("profesionales"); if (opciones1 instanceof List<?>) { for (Object fila : (List<?>) opciones1) { pe.com.smylive.bean.ProfesionalBean opcion1 = dato(fila, pe.com.smylive.bean.ProfesionalBean.class); if (opcion1 != null) { %><option value="<%= seguro(opcion1.getIdProfesional()) %>"<%= java.util.Objects.equals((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdProfesional()), opcion1.getIdProfesional()) ? " selected" : "" %>><%= mostrar("", opcion1.getNombres()) %></option><% } } } else { %><% if ((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdProfesional()) != null && !Integer.valueOf(0).equals((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdProfesional()))) { %><option value="<%= valorInput((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdProfesional()), "select") %>" selected><%= valorInput((b_HorarioBean == null ? null : (Object) b_HorarioBean.getIdProfesional()), "select") %></option><% } %><% } %></select></label>
<label class="field"><span>Procedimiento</span><select id="idProcedimiento" name="idProcedimiento" aria-label="Procedimiento"><option value="">[Procedimiento]</option><% Object opciones2 = request.getAttribute("procedimientos"); if (opciones2 instanceof List<?>) { for (Object fila : (List<?>) opciones2) { pe.com.smylive.bean.DetallePlanTratamientoBean opcion2 = dato(fila, pe.com.smylive.bean.DetallePlanTratamientoBean.class); if (opcion2 != null) { %><option value="<%= seguro(opcion2.getIdProcedimiento()) %>"<%= java.util.Objects.equals((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), opcion2.getIdProcedimiento()) ? " selected" : "" %>><%= mostrar("", opcion2.getNombreProcedimiento()) %></option><% } } } else { %><% if ((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()) != null && !Integer.valueOf(0).equals((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()))) { %><option value="<%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), "select") %>" selected><%= valorInput((b_DetallePlanTratamientoBean == null ? null : (Object) b_DetallePlanTratamientoBean.getIdProcedimiento()), "select") %></option><% } %><% } %></select></label>
<div class="table-wrap"><table><thead><tr><th scope="col"></th><th scope="col">Lun</th><th scope="col">Mar</th><th scope="col">Mié</th><th scope="col">Jue</th><th scope="col">Vie</th></tr></thead><tbody><tr class="example"><td>09:00</td><td>Libre</td><td>Ocupado</td><td>Libre</td><td>Libre</td><td>Libre</td></tr><tr class="example"><td>10:30</td><td>Libre</td><td>Libre</td><td>Selecc.</td><td>Ocupado</td><td>Libre</td></tr><tr class="example"><td>12:00</td><td>Ocupado</td><td>Libre</td><td>Libre</td><td>Bloqueado</td><td>Libre</td></tr><tr class="example"><td>15:00</td><td>Libre</td><td>Libre</td><td>Ocupado</td><td>Libre</td><td>Libre</td></tr></tbody></table></div>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/registrarCita.jsp">Registrar agendamiento en el bloque</a></div>
</form>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
