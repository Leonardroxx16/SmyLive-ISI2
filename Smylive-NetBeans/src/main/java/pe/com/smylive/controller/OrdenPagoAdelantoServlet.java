package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * OrdenPagoAdelantoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores <code>AAAAAAGhM91OdvZQuO0=</code></li>
 * <li>Gestion plan de tratamiento / DC_GenerarOrdenPagoAdelanto(50%) <code>AAAAAAGhTK/Z42QSpcM=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion plan de tratamiento / DC_GenerarOrdenPagoAdelanto(50%). AS Asistente Dental (vía frmGenerarOrdenAdelanto); AS Recepcionista (vía frmGenerarOrdenAdelanto).</li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50%. AS Asistente Dental (vía frmRegistrarAvanceTratamiento); AS Odontologa (vía frmRegistrarAvanceTratamiento); AS Recepcionista (vía frmRegistrarAvanceTratamiento).</li>
 * </ul>
 */
@WebServlet("/OrdenPagoAdelantoServlet")
public class OrdenPagoAdelantoServlet extends HttpServlet {

    public OrdenPagoAdelantoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoServlet.doPost.");
    }

    public void generarOrdenAdelanto() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoServlet.generarOrdenAdelanto.");
    }

    public void consultarOrdenAdelanto() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenPagoAdelantoServlet.consultarOrdenAdelanto.");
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
