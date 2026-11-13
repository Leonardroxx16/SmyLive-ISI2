package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * CitaServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / Controladores <code>AAAAAAGhM/jkZ7DowYw=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_EmitirConfirmacionCita <code>AAAAAAGhTV8ZLehTIjE=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Cita para el paciente / Controladores <code>AAAAAAGhM8opN7CqoJY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarAsistenciaoInasistenciadePaciente <code>AAAAAAGhTKssZS3nWdw=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Agendar cita / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia. AS Recepcionista (vía frmGestionarDisponibilidadSemanal).</li>
 * <li>Gestion de Agendar cita / DC_EmitirConfirmacionCita. AS Asistente Dental (vía frmRegistrarCita); AS Recepcionista (vía frmRegistrarCita).</li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica. AS Asistente Dental (vía frmConsultarDisponibilidad); AS Paciente (vía frmRegistrarCita); AS Recepcionista (vía frmConsultarDisponibilidad).</li>
 * <li>Gestion de Cita para el paciente / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita. AS Asistente Dental (vía frmConfirmarCita); AS Recepcionista (vía frmConfirmarCita).</li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarAsistenciaoInasistenciadePaciente. AS Asistente Dental (vía frmRegistrarAsistencia); AS Recepcionista (vía frmRegistrarAsistencia).</li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental. AS Paciente (vía agendarCita.jsp); AS Recepcionista (vía frmAgendarCita).</li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita. AS Recepcionista (vía frmCancelarCita); AS Recepcionista (vía frmReprogramarCita).</li>
 * </ul>
 */
@WebServlet("/CitaServlet")
public class CitaServlet extends HttpServlet {

    public CitaServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServlet.doPost.");
    }

    public void agendarCita() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServlet.agendarCita.");
    }

    public void reprogramarCita() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServlet.reprogramarCita.");
    }

    public void cancelarCita() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServlet.cancelarCita.");
    }

    public void confirmarCita() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServlet.confirmarCita.");
    }

    public void registrarAsistencia() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServlet.registrarAsistencia.");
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
