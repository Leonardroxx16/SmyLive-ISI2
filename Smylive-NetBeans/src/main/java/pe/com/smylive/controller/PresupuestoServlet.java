package pe.com.smylive.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * PresupuestoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores <code>AAAAAAGhM91OdvZQuO0=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPresupuestoProcedimientos <code>AAAAAAGhTK+V31PUD8c=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento. AS Odontologa (vía frmRegistrarAceptacionPlan); AS Paciente (vía frmRegistrarAceptacionPlan).</li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPresupuestoProcedimientos. AS Recepcionista (vía frmConsultarPresupuesto).</li>
 * </ul>
 */
@WebServlet("/PresupuestoServlet")
public class PresupuestoServlet extends HttpServlet {

    public PresupuestoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServlet.doPost.");
    }

    public void generarPresupuesto() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServlet.generarPresupuesto.");
    }

    public void aceptarPresupuesto() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServlet.aceptarPresupuesto.");
    }

    public void rechazarPresupuesto() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PresupuestoServlet.rechazarPresupuesto.");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED, "Flujo HTTP sin contrato en el DCD.");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.sendError(HttpServletResponse.SC_NOT_IMPLEMENTED, "Flujo HTTP sin contrato en el DCD.");
    }
}
