package pe.com.smylive.service;

import pe.com.smylive.bean.PresupuestoBean;
import pe.com.smylive.dao.PresupuestoDAO;

/**
 * PresupuestoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Clases <code>AAAAAAGhM9xSZ9qWCbM=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPresupuestoProcedimientos <code>AAAAAAGhTK+V31PUD8c=</code></li>
 * </ul>
 */
public class PresupuestoServiceImp implements IPresupuestoService {
    private PresupuestoDAO presupuestoDAO = new PresupuestoDAO();

    public PresupuestoServiceImp() {
    }

    @Override
    public boolean generarPresupuesto(PresupuestoBean presupuesto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServiceImp.generarPresupuesto.");
    }

    @Override
    public PresupuestoBean consultarPresupuestoPorPlan(int idPlanTratamiento) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServiceImp.consultarPresupuestoPorPlan.");
    }

    @Override
    public boolean aceptarPresupuesto(int idPresupuesto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServiceImp.aceptarPresupuesto.");
    }

    @Override
    public boolean rechazarPresupuesto(int idPresupuesto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServiceImp.rechazarPresupuesto.");
    }
}
