package pe.com.smylive.dao;

import pe.com.smylive.bean.OrdenPagoAdelantoBean;

/**
 * IOrdenPagoAdelantoDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de OrdenPagoAdelantoDAO.</p>
 */
public interface IOrdenPagoAdelantoDAO {

    public boolean generarOrdenAdelanto(OrdenPagoAdelantoBean orden);

    public OrdenPagoAdelantoBean obtenerOrdenPorPlan(int idPlanTratamiento);

    public boolean actualizarEstadoOrden(int idOrdenPagoAdelanto, String nuevoEstado);
}
