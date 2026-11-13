package pe.com.smylive.dao;

import java.sql.Connection;
import pe.com.smylive.bean.PresupuestoBean;

/**
 * PresupuestoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DAO <code>AAAAAAGhM9ylL+PUoaU=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPresupuestoProcedimientos <code>AAAAAAGhTK+V31PUD8c=</code></li>
 * </ul>
 */
public class PresupuestoDAO implements IPresupuestoDAO {
    private Connection cn;

    public PresupuestoDAO() {
    }

    @Override
    public boolean registrarPresupuesto(PresupuestoBean presupuesto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoDAO.registrarPresupuesto.");
    }

    @Override
    public PresupuestoBean obtenerPresupuestoPorPlan(int idPlanTratamiento) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoDAO.obtenerPresupuestoPorPlan.");
    }

    @Override
    public boolean actualizarEstadoPresupuesto(int idPresupuesto, String nuevoEstado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoDAO.actualizarEstadoPresupuesto.");
    }
}
