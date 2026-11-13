package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * OrdenCompraServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Controladores <code>AAAAAAGhM+ThrzLNAgU=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago <code>AAAAAAGhTUtzBK/at9E=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor. AS Asistente Dental (vía frmGenerarOrdenCompra); AS Recepcionista (vía frmGenerarOrdenCompra).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago. AS Recepcionista (vía frmRegistrarComprobantePago).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
@WebServlet("/OrdenCompraServlet")
public class OrdenCompraServlet extends HttpServlet {

    public OrdenCompraServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraServlet.doPost.");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }
}
