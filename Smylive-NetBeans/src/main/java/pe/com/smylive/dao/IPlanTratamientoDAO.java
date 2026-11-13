package pe.com.smylive.dao;

import java.util.ArrayList;
import pe.com.smylive.bean.PlanTratamientoBean;

/**
 * IPlanTratamientoDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de PlanTratamientoDAO.</p>
 */
public interface IPlanTratamientoDAO {

    public boolean registrarPlanTratamiento(PlanTratamientoBean plan);

    public PlanTratamientoBean obtenerPlanPorId(int idPlanTratamiento);

    public ArrayList<PlanTratamientoBean> listarPlanesPorPaciente(int idPaciente);

    public boolean actualizarEstadoPlan(int idPlanTratamiento, String nuevoEstado);

    public String obtenerUltimoCodigoPlan();
}
