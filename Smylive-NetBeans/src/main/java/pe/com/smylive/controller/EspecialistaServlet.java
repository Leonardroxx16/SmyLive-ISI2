package pe.com.smylive.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * EspecialistaServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores <code>AAAAAAGhMegayoYQ0HI=</code></li>
 * <li>Atencion de consultas externas / DC_ConsultarEspecialistas <code>AAAAAAGhMehOE4qv07s=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Atencion de consultas externas / DC_ConsultarEspecialistas. AS Odontologa (vía consultarEspecialistas.jsp).</li>
 * </ul>
 */
@WebServlet("/EspecialistaServlet")
public class EspecialistaServlet extends HttpServlet {

    public EspecialistaServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaServlet.doPost.");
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
