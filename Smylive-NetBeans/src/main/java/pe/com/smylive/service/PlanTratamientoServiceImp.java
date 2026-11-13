package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.DetallePlanTratamientoBean;
import pe.com.smylive.bean.PlanTratamientoBean;
import pe.com.smylive.dao.DetallePlanTratamientoDAO;
import pe.com.smylive.dao.PlanTratamientoDAO;

/**
 * PlanTratamientoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Clases <code>AAAAAAGhM9xSZ9qWCbM=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 */
public class PlanTratamientoServiceImp implements IPlanTratamientoService {
    private PlanTratamientoDAO planDAO = new PlanTratamientoDAO();
    private DetallePlanTratamientoDAO detalleDAO = new DetallePlanTratamientoDAO();

    public PlanTratamientoServiceImp() {
    }

    @Override
    public boolean registrarPlanTratamiento(PlanTratamientoBean plan, List<DetallePlanTratamientoBean> detalles) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServiceImp.registrarPlanTratamiento.");
    }

    @Override
    public PlanTratamientoBean consultarPlanPorId(int idPlanTratamiento) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServiceImp.consultarPlanPorId.");
    }

    @Override
    public List<PlanTratamientoBean> consultarPlanesPorPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServiceImp.consultarPlanesPorPaciente.");
    }

    @Override
    public boolean cambiarEstadoPlan(int idPlanTratamiento, String nuevoEstado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServiceImp.cambiarEstadoPlan.");
    }

    @Override
    public boolean registrarAvanceSesion(int idDetallePlan, int sesionesEjecutadas) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServiceImp.registrarAvanceSesion.");
    }
}
