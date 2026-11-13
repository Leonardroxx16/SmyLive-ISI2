package pe.com.smylive.service;

import pe.com.smylive.bean.OrdenPagoAdelantoBean;

/**
 * IOrdenPagoAdelantoService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DC_GenerarOrdenPagoAdelanto(50%) <code>AAAAAAGhTK/Z42QSpcM=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * <li>Gestion plan de tratamiento / Interfaces <code>AAAAAAGhM9xfV980bVs=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IOrdenPagoAdelantoDAO ordenAdelantoDAO</code>.</p>
 */
public interface IOrdenPagoAdelantoService {

    public boolean generarOrdenAdelanto(OrdenPagoAdelantoBean orden);

    public OrdenPagoAdelantoBean consultarOrdenPorPlan(int idPlanTratamiento);

    public boolean actualizarEstadoOrden(int idOrdenPagoAdelanto, String estado);
}
