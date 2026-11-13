package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * EstudioRadiograficoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores <code>AAAAAAGhMegayoYQ0HI=</code></li>
 * <li>Atencion de consultas externas / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhNBZjB/IO99w=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEstudioRadiografico <code>AAAAAAGhNcRzsXCLMYc=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Atencion de consultas externas / DC_AdjuntarEstudioRadiografico. AS Asistente Dental (vía adjuntarEstudioRadiografico.jsp); AS Especialista_Externo (vía frmAdjuntarEstudio); AS Odontologa (vía adjuntarEstudioRadiografico.jsp).</li>
 * <li>Atencion de consultas externas / DC_RegistrarEstudioRadiografico. AS Asistente Dental (vía registrarEstudioRadiografico.jsp); AS Odontologa (vía registrarEstudioRadiografico.jsp).</li>
 * </ul>
 */
@MultipartConfig(maxFileSize = 10485760, maxRequestSize = 11534336)
@WebServlet("/EstudioRadiograficoServlet")
public class EstudioRadiograficoServlet extends HttpServlet {

    public EstudioRadiograficoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoServlet.doPost.");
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
