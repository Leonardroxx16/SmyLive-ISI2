package pe.com.smylive.dao;

import java.util.ArrayList;
import pe.com.smylive.bean.DetallePlanTratamientoBean;

/**
 * IDetallePlanTratamientoDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de DetallePlanTratamientoDAO.</p>
 */
public interface IDetallePlanTratamientoDAO {

    public boolean registrarDetallesPlan(ArrayList<DetallePlanTratamientoBean> detalles);

    public ArrayList<DetallePlanTratamientoBean> listarDetallesPorPlan(int idPlanTratamiento);

    public boolean actualizarEstadoProcedimiento(int idDetallePlan, String nuevoEstado, int sesionesEjecutadas);
}
