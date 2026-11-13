package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * PagoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_GenerarReporte <code>AAAAAAGhTUYsoXmC8qA=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta <code>AAAAAAGhTWJC+Q492Og=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta. AS Recepcionista (vía frmConsultarSaldo).</li>
 * <li>Gestion de cobranza / DC_GenerarReporte. AS Asistente Dental (vía frmGenerarReporte); AS Recepcionista (vía frmGenerarReporte).</li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo. AS Recepcionista (vía frmRegistrarPago).</li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta. AS Recepcionista (vía frmProcesarPagoTarjeta); POS  (vía frmProcesarPagoTarjeta).</li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion. AS Asistente Dental (vía frmRegistrarPago); AS Paciente (vía frmRegistrarPago); AS Recepcionista (vía frmRegistrarPago).</li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
@WebServlet("/PagoServlet")
public class PagoServlet extends HttpServlet {

    public PagoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServlet.doPost.");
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
