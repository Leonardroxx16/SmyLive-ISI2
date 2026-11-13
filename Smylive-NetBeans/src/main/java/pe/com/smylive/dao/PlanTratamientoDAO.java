package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.ArrayList;
import pe.com.smylive.bean.PlanTratamientoBean;

/**
 * PlanTratamientoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DAO <code>AAAAAAGhM9ylL+PUoaU=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 */
public class PlanTratamientoDAO implements IPlanTratamientoDAO {
    private Connection cn;

    public PlanTratamientoDAO() {
    }

    @Override
    public boolean registrarPlanTratamiento(PlanTratamientoBean plan) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoDAO.registrarPlanTratamiento.");
    }

    @Override
    public PlanTratamientoBean obtenerPlanPorId(int idPlanTratamiento) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoDAO.obtenerPlanPorId.");
    }

    @Override
    public ArrayList<PlanTratamientoBean> listarPlanesPorPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoDAO.listarPlanesPorPaciente.");
    }

    @Override
    public boolean actualizarEstadoPlan(int idPlanTratamiento, String nuevoEstado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoDAO.actualizarEstadoPlan.");
    }

    @Override
    public String obtenerUltimoCodigoPlan() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoDAO.obtenerUltimoCodigoPlan.");
    }
}
