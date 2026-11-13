package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * OdontogramaServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores <code>AAAAAAGhM91OdvZQuO0=</code></li>
 * <li>Gestion plan de tratamiento / DC_ActualizarodontogramaEvolucion <code>AAAAAAGhTK+jB1k+p7M=</code></li>
 * <li>Gestion plan de tratamiento / DC_DiagnosticarOdontogramaInicial <code>AAAAAAGhTK+GvU5qrow=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion plan de tratamiento / DC_ActualizarodontogramaEvolucion. AS Odontologa (vía frmRegistrarOdontograma).</li>
 * <li>Gestion plan de tratamiento / DC_DiagnosticarOdontogramaInicial. AS Odontologa (vía frmRegistrarOdontograma).</li>
 * </ul>
 */
@WebServlet("/OdontogramaServlet")
public class OdontogramaServlet extends HttpServlet {

    public OdontogramaServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaServlet.doPost.");
    }

    public void registrarOdontogramaInicial() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaServlet.registrarOdontogramaInicial.");
    }

    public void actualizarOdontogramaEvolucion() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaServlet.actualizarOdontogramaEvolucion.");
    }

    public void consultarOdontograma() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaServlet.consultarOdontograma.");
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
