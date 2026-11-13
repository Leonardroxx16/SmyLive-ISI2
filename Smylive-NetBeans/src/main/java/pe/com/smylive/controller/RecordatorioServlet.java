package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * RecordatorioServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Controladores <code>AAAAAAGhM8opN7CqoJY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita. AS Sistema de Notificaciones (vía AdaptadorNotificaciones).</li>
 * </ul>
 */
@WebServlet("/RecordatorioServlet")
public class RecordatorioServlet extends HttpServlet {

    public RecordatorioServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioServlet.doPost.");
    }

    public void enviarRecordatorio() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioServlet.enviarRecordatorio.");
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
