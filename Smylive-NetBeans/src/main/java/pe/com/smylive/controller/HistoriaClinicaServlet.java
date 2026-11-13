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
 * HistoriaClinicaServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Controladores <code>AAAAAAGhM/DFyHz9Rqo=</code></li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhTU7eAcWKnGQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica <code>AAAAAAGhTU7wgcr0UiY=</code></li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica <code>AAAAAAGhM/DPhoGbobw=</code></li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha <code>AAAAAAGhTU8C2NBeUkQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico. AS Odontologa (vía frmGestionarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica. AS Odontologa (vía frmGestionarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica. AS Asistente Dental (vía frmConsultarHistoriaClinica); AS Odontologa (vía frmConsultarHistoriaClinica); AS Recepcionista (vía frmConsultarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha. AS Odontologa (vía frmMostrarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma. AS Odontologa (vía frmGestionarHistoriaClinica).</li>
 * </ul>
 */
@MultipartConfig(maxFileSize = 10485760, maxRequestSize = 11534336)
@WebServlet("/HistoriaClinicaServlet")
public class HistoriaClinicaServlet extends HttpServlet {

    public HistoriaClinicaServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServlet.doPost.");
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
