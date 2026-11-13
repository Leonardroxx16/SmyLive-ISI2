package pe.com.smylive.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ProveedorServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Controladores <code>AAAAAAGhM+ThrzLNAgU=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarCatalogoProveedoresAutorizados <code>AAAAAAGhTUtiP6pwfwE=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarCatalogoProveedoresAutorizados. AS Recepcionista (vía frmConsultarCatalogoProveedores).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor. AS Asistente Dental (vía frmGenerarOrdenCompra); AS Recepcionista (vía frmGenerarOrdenCompra).</li>
 * </ul>
 */
@WebServlet("/ProveedorServlet")
public class ProveedorServlet extends HttpServlet {

    public ProveedorServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProveedorServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProveedorServlet.doPost.");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED, "Flujo HTTP sin contrato en el DCD.");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED, "Flujo HTTP sin contrato en el DCD.");
    }
}
