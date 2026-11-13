package pe.com.smylive.service;

import pe.com.smylive.bean.PresupuestoBean;

/**
 * IPresupuestoService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPresupuestoProcedimientos <code>AAAAAAGhTK+V31PUD8c=</code></li>
 * <li>Gestion plan de tratamiento / Interfaces <code>AAAAAAGhM9xfV980bVs=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IPresupuestoDAO presupuestoDAO</code>.</p>
 */
public interface IPresupuestoService {

    public boolean generarPresupuesto(PresupuestoBean presupuesto);

    public PresupuestoBean consultarPresupuestoPorPlan(int idPlanTratamiento);

    public boolean aceptarPresupuesto(int idPresupuesto);

    public boolean rechazarPresupuesto(int idPresupuesto);
}
