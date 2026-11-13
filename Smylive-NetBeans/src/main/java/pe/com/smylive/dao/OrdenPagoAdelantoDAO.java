package pe.com.smylive.dao;

import java.sql.Connection;
import pe.com.smylive.bean.OrdenPagoAdelantoBean;

/**
 * OrdenPagoAdelantoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DAO <code>AAAAAAGhM9ylL+PUoaU=</code></li>
 * <li>Gestion plan de tratamiento / DC_GenerarOrdenPagoAdelanto(50%) <code>AAAAAAGhTK/Z42QSpcM=</code></li>
 * </ul>
 */
public class OrdenPagoAdelantoDAO implements IOrdenPagoAdelantoDAO {
    private Connection cn;

    public OrdenPagoAdelantoDAO() {
    }

    @Override
    public boolean generarOrdenAdelanto(OrdenPagoAdelantoBean orden) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoDAO.generarOrdenAdelanto.");
    }

    @Override
    public OrdenPagoAdelantoBean obtenerOrdenPorPlan(int idPlanTratamiento) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoDAO.obtenerOrdenPorPlan.");
    }

    @Override
    public boolean actualizarEstadoOrden(int idOrdenPagoAdelanto, String nuevoEstado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoDAO.actualizarEstadoOrden.");
    }
}
