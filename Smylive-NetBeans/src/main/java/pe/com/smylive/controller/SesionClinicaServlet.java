package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * SesionClinicaServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Controladores <code>AAAAAAGhM/DFyHz9Rqo=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma. AS Odontologa (vía frmGestionarHistoriaClinica).</li>
 * </ul>
 */
@WebServlet("/SesionClinicaServlet")
public class SesionClinicaServlet extends HttpServlet {

    public SesionClinicaServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaServlet.doPost.");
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
