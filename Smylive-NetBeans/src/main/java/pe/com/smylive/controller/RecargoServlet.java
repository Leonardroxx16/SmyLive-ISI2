package pe.com.smylive.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * RecargoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS <code>AAAAAAGhTUZssYntdoU=</code></li>
 * <li>Gestion de horarios / DC_CalcularRecargoComisionBancaria <code>AAAAAAGhTWJ2eh57u8I=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS. AS Recepcionista (vía frmProcesarPagoTarjeta); POS  (vía frmProcesarPagoTarjeta).</li>
 * <li>Gestion de horarios / DC_CalcularRecargoComisionBancaria. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
@WebServlet("/RecargoServlet")
public class RecargoServlet extends HttpServlet {

    public RecargoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoServlet.doPost.");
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
