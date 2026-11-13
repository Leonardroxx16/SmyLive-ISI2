package pe.com.smylive.dao;

import pe.com.smylive.bean.PresupuestoBean;

/**
 * IPresupuestoDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de PresupuestoDAO.</p>
 */
public interface IPresupuestoDAO {

    public boolean registrarPresupuesto(PresupuestoBean presupuesto);

    public PresupuestoBean obtenerPresupuestoPorPlan(int idPlanTratamiento);

    public boolean actualizarEstadoPresupuesto(int idPresupuesto, String nuevoEstado);
}
