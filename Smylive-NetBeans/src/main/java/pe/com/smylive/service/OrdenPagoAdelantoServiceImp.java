package pe.com.smylive.service;

import pe.com.smylive.bean.OrdenPagoAdelantoBean;
import pe.com.smylive.dao.OrdenPagoAdelantoDAO;

/**
 * OrdenPagoAdelantoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Clases <code>AAAAAAGhM9xSZ9qWCbM=</code></li>
 * <li>Gestion plan de tratamiento / DC_GenerarOrdenPagoAdelanto(50%) <code>AAAAAAGhTK/Z42QSpcM=</code></li>
 * </ul>
 */
public class OrdenPagoAdelantoServiceImp implements IOrdenPagoAdelantoService {
    private OrdenPagoAdelantoDAO ordenAdelantoDAO = new OrdenPagoAdelantoDAO();

    public OrdenPagoAdelantoServiceImp() {
    }

    @Override
    public boolean generarOrdenAdelanto(OrdenPagoAdelantoBean orden) {
        return ordenAdelantoDAO.generarOrdenAdelanto(orden);
    }

    @Override
    public OrdenPagoAdelantoBean consultarOrdenPorPlan(int idPlanTratamiento) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoServiceImp.consultarOrdenPorPlan.");
    }

    @Override
    public boolean actualizarEstadoOrden(int idOrdenPagoAdelanto, String estado) {
        return ordenAdelantoDAO.actualizarEstadoOrden(idOrdenPagoAdelanto, estado);
    }
}
