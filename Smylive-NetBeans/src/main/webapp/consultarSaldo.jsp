<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/vistas/comun.jspf" %>
<% String marcoPortal = "4.1"; %>
<!doctype html>
<html lang="es">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Estado de cuenta y saldo pendiente · Smylive</title>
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
pe.com.smylive.bean.EstadoCuentaBean b_EstadoCuentaBean = dato(request.getAttribute("EstadoCuentaBean"), pe.com.smylive.bean.EstadoCuentaBean.class);
%>
<h1>Estado de cuenta y saldo pendiente</h1>
<% if (request.getAttribute("mensajeVista") != null) { %><p class="status" role="status"><%= seguro(request.getAttribute("mensajeVista")) %></p><% } %>
<form class="stack" method="post" action="<%= request.getContextPath() %>/PagoServlet">
<input type="hidden" name="_pantalla" value="consultarSaldo">
<label class="field"><span>Paciente</span><input type="number" id="idPaciente" name="idPaciente" aria-label="Paciente" value="<%= valorInput((b_EstadoCuentaBean == null ? null : (Object) b_EstadoCuentaBean.getIdPaciente()), "number") %>" placeholder="María Torres Quispe"></label>
<div class="actions"><button type="submit" class="button" name="_accion" value="doGet" formaction="<%= request.getContextPath() %>/PagoServlet" formmethod="get">Buscar</button></div>
<p class="readout"><strong>Total tratamiento:</strong> <%= mostrar("S/ 2,800", (b_EstadoCuentaBean == null ? null : (Object) b_EstadoCuentaBean.getTotalTratamiento())) %></p>
<p class="readout"><strong>Pagado:</strong> <%= mostrar("S/ 1,400", (b_EstadoCuentaBean == null ? null : (Object) b_EstadoCuentaBean.getTotalPagado())) %></p>
<p class="readout"><strong>Saldo pendiente:</strong> <%= mostrar("S/ 1,400", (b_EstadoCuentaBean == null ? null : (Object) b_EstadoCuentaBean.getSaldoPendiente())) %></p>
<h2>Órdenes de pago por cobrar</h2>
<div class="table-wrap"><table><thead><tr><th scope="col">Orden</th><th scope="col">Concepto</th><th scope="col">Monto</th></tr></thead><tbody><% Object filas1 = request.getAttribute("ordenesPago"); if (filas1 instanceof List<?>) { for (Object fila1 : (List<?>) filas1) { pe.com.smylive.bean.OrdenPagoAdelantoBean item = dato(fila1, pe.com.smylive.bean.OrdenPagoAdelantoBean.class); if (item != null) { %><tr><td><%= mostrar("", item.getCodigoOrden()) %></td><td><%= mostrar("", item.getConcepto()) %></td><td><%= mostrar("", item.getMontoAdelanto()) %></td></tr><% } } } else { %><tr class="example"><td>Orden 1</td><td>Adelanto</td><td>S/ 1,400</td></tr><% } %></tbody></table></div>
<p class="note">Pago atrasado: más de 5 días sin comunicación</p>
<div class="actions"><a class="button secondary" href="<%= request.getContextPath() %>/registrarPago.jsp">Cobrar orden seleccionada</a></div>
</form>
<nav class="portal-next" aria-label="Accesos relacionados"><a class="portal-next-link" href="<%= request.getContextPath() %>/procesarPagoTarjeta.jsp">Registrar Pago / POS <span aria-hidden="true">→</span></a></nav>
</article>
    <%@ include file="/WEB-INF/vistas/portal-fin.jspf" %>
</body>
</html>
