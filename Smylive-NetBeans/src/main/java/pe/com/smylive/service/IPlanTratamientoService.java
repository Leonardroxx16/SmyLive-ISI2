package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.DetallePlanTratamientoBean;
import pe.com.smylive.bean.PlanTratamientoBean;

/**
 * IPlanTratamientoService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * <li>Gestion plan de tratamiento / Interfaces <code>AAAAAAGhM9xfV980bVs=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IPlanTratamientoDAO planDAO, IDetallePlanTratamientoDAO detalleDAO</code>.</p>
 */
public interface IPlanTratamientoService {

    public boolean registrarPlanTratamiento(PlanTratamientoBean plan, List<DetallePlanTratamientoBean> detalles);

    public PlanTratamientoBean consultarPlanPorId(int idPlanTratamiento);

    public List<PlanTratamientoBean> consultarPlanesPorPaciente(int idPaciente);

    public boolean cambiarEstadoPlan(int idPlanTratamiento, String nuevoEstado);

    public boolean registrarAvanceSesion(int idDetallePlan, int sesionesEjecutadas);
}
