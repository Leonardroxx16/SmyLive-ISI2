package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ComprobanteServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTWJj6RkR8lY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico. AS Recepcionista (vía frmEmitirComprobante).</li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de horarios / DC_EmitirComprobantePagoElectronico. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
@WebServlet("/ComprobanteServlet")
public class ComprobanteServlet extends HttpServlet {

    public ComprobanteServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteServlet.doPost.");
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
