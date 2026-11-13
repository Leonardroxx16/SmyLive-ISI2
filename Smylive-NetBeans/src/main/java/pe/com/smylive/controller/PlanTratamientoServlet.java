package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * PlanTratamientoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores <code>AAAAAAGhM91OdvZQuO0=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento. AS Odontologa (vía frmRegistrarAvanceTratamiento).</li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento. AS Odontologa (vía frmRegistrarAceptacionPlan); AS Paciente (vía frmRegistrarAceptacionPlan).</li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica. AS Odontologa (vía frmRegistrarPlanTratamiento).</li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50%. AS Asistente Dental (vía frmRegistrarAvanceTratamiento); AS Odontologa (vía frmRegistrarAvanceTratamiento); AS Recepcionista (vía frmRegistrarAvanceTratamiento).</li>
 * </ul>
 */
@WebServlet("/PlanTratamientoServlet")
public class PlanTratamientoServlet extends HttpServlet {

    public PlanTratamientoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServlet.doPost.");
    }

    public void registrarPlanTratamiento() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServlet.registrarPlanTratamiento.");
    }

    public void registrarAceptacionPlan() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServlet.registrarAceptacionPlan.");
    }

    public void registrarAvanceTratamiento() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServlet.registrarAvanceTratamiento.");
    }

    public void cambiarEstadoPlan() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PlanTratamientoServlet.cambiarEstadoPlan.");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }
}
