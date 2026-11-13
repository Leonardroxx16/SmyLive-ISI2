package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import pe.com.smylive.service.IHorarioService;

/**
 * HorarioServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / Controladores <code>AAAAAAGhM/jkZ7DowYw=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica <code>AAAAAAGhM/jtrbWzrms=</code></li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno <code>AAAAAAGhTV893fMnbp4=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de horarios / Controladores <code>AAAAAAGhNAGaHdrk9iE=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Agendar cita / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia. AS Recepcionista (vía frmGestionarDisponibilidadSemanal).</li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica. AS Asistente Dental (vía frmConsultarDisponibilidad); AS Paciente (vía frmConsultarDisponibilidad); AS Recepcionista (vía frmConsultarDisponibilidad).</li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno. AS Asistente Dental (vía frmGestionarDisponibilidadSemanal); AS Especialista_Externo (vía frmGestionarDisponibilidadSemanal); AS Recepcionista (vía frmGestionarDisponibilidadSemanal).</li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica. AS Asistente Dental (vía frmConsultarDisponibilidad); AS Paciente (vía frmRegistrarCita); AS Recepcionista (vía frmConsultarDisponibilidad).</li>
 * <li>Gestion de horarios / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion. AS Asistente Dental (vía frmModificarHorario); AS Odontologa (vía frmModificarHorario); AS Recepcionista (vía frmModificarHorario).</li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo. AS Especialista_Externo (vía frmGestionarDisponibilidadSemanal); AS Odontologa (vía frmGestionarDisponibilidadSemanal).</li>
 * </ul>
 */
@WebServlet("/HorarioServlet")
public class HorarioServlet extends HttpServlet {
    private IHorarioService horarioService;

    public HorarioServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServlet.doPost.");
    }

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }

    public void programarAgenda() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServlet.programarAgenda.");
    }

    public void modificarHorario() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServlet.modificarHorario.");
    }

    public void bloquearTurno() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServlet.bloquearTurno.");
    }
}
