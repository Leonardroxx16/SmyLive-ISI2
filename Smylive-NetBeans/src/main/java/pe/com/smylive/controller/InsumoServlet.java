package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * InsumoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Controladores <code>AAAAAAGhM+ThrzLNAgU=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede <code>AAAAAAGhTUtSTqUGbgg=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento <code>AAAAAAGhM+T0hjwJ2Tc=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds <code>AAAAAAGhTUuWIbquq+o=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede. AS Asistente Dental (vía frmConsultarStock); AS Recepcionista (vía frmConsultarStock).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos. AS Recepcionista (vía frmDevolverInsumosDefectuosos).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor. AS Asistente Dental (vía frmGenerarOrdenCompra); AS Recepcionista (vía frmGenerarOrdenCompra).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento. AS Asistente Dental (vía frmRegistrarRequerimiento); AS Recepcionista (vía frmRegistrarRequerimiento).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds. AS Asistente Dental (vía frmRegistrarTrasladoInsumos); AS Recepcionista (vía frmRegistrarTrasladoInsumos).</li>
 * </ul>
 */
@WebServlet("/InsumoServlet")
public class InsumoServlet extends HttpServlet {

    public InsumoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoServlet.doPost.");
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
