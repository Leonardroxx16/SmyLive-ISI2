package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * PacienteServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Controladores <code>AAAAAAGhM8opN7CqoJY=</code></li>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta. AS Recepcionista (vía frmConsultarSaldo).</li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo. AS Recepcionista (vía frmRegistrarPago).</li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
@WebServlet("/PacienteServlet")
public class PacienteServlet extends HttpServlet {

    public PacienteServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteServlet.doPost.");
    }

    public void buscarPacientePorDni() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteServlet.buscarPacientePorDni.");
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
