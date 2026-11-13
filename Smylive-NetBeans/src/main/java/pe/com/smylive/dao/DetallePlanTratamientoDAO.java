package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.ArrayList;
import pe.com.smylive.bean.DetallePlanTratamientoBean;

/**
 * DetallePlanTratamientoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DAO <code>AAAAAAGhM9ylL+PUoaU=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 */
public class DetallePlanTratamientoDAO implements IDetallePlanTratamientoDAO {
    private Connection cn;

    public DetallePlanTratamientoDAO() {
    }

    @Override
    public boolean registrarDetallesPlan(ArrayList<DetallePlanTratamientoBean> detalles) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DetallePlanTratamientoDAO.registrarDetallesPlan.");
    }

    @Override
    public ArrayList<DetallePlanTratamientoBean> listarDetallesPorPlan(int idPlanTratamiento) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DetallePlanTratamientoDAO.listarDetallesPorPlan.");
    }

    @Override
    public boolean actualizarEstadoProcedimiento(int idDetallePlan, String nuevoEstado, int sesionesEjecutadas) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DetallePlanTratamientoDAO.actualizarEstadoProcedimiento.");
    }
}
