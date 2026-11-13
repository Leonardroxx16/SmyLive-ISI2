package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * DerivacionServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores <code>AAAAAAGhMegayoYQ0HI=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarDerivacion <code>AAAAAAGhNBZSFujStcw=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Atencion de consultas externas / DC_RegistrarDerivacion. AS Odontologa (vía consultarEspecialistas.jsp).</li>
 * </ul>
 */
@WebServlet("/DerivacionServlet")
public class DerivacionServlet extends HttpServlet {

    public DerivacionServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionServlet.doPost.");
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
