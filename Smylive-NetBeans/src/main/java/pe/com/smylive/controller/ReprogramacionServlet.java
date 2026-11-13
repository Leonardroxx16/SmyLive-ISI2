package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import pe.com.smylive.service.IReprogramacionService;

/**
 * ReprogramacionServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Controladores <code>AAAAAAGhNAGaHdrk9iE=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de horarios / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda. AS Asistente Dental (vía frmReprogramarCitas); AS Recepcionista (vía frmReprogramarCitas).</li>
 * </ul>
 */
@WebServlet("/ReprogramacionServlet")
public class ReprogramacionServlet extends HttpServlet {
    private IReprogramacionService reprogramacionService;

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }

    public void previsualizarReprogramacion() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionServlet.previsualizarReprogramacion.");
    }

    public void confirmarReprogramacionMasiva() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionServlet.confirmarReprogramacionMasiva.");
    }
}
