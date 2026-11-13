package pe.com.smylive.service;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.ReprogramacionBean;
import pe.com.smylive.dao.CitaDAO;
import pe.com.smylive.dao.ICitaDAO;
import pe.com.smylive.dao.IReservaTurnoDAO;
import pe.com.smylive.dao.ReservaTurnoDAO;

/**
 * CitaServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / Clases <code>AAAAAAGhM/cPbosUOi4=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_EmitirConfirmacionCita <code>AAAAAAGhTV8ZLehTIjE=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Cita para el paciente / Clases <code>AAAAAAGhM9Qw4L6h/S8=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarAsistenciaoInasistenciadePaciente <code>AAAAAAGhTKssZS3nWdw=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * <li>Gestion de horarios / Clases <code>AAAAAAGhNAFe778wFi0=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * </ul>
 * <p>Realizaciones UML con retornos incompatibles: pe.com.smylive.service.ICitaService.</p>
 */
public class CitaServiceImp {
    private ICitaDAO citaDAO = new CitaDAO();
    private IReservaTurnoDAO reservaDAO = new ReservaTurnoDAO();

    public CitaServiceImp() {
    }

    public boolean registrarCita(CitaBean c) {
        return citaDAO.registrarCita(c);
    }

    public CitaBean consultarCitaPorId(int idCita) {
        return citaDAO.obtenerCitaPorId(idCita);
    }

    public List<CitaBean> consultarCitasPorPaciente(int idPaciente) {
        return citaDAO.listarCitasPorPaciente(idPaciente);
    }

    public List<CitaBean> consultarCitasPorFechaYSede(Date fecha, int idSede) {
        return citaDAO.listarCitasPorFechaYSede(fecha, idSede);
    }

    public boolean registrarConfirmacionCita(int idCita, String canalConfirmacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.registrarConfirmacionCita.");
    }

    public boolean registrarAsistencia(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.registrarAsistencia.");
    }

    public boolean registrarInasistencia(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.registrarInasistencia.");
    }

    public boolean reprogramarCita(int idCita, Date nuevaFecha, String nuevaHora) {
        return citaDAO.reprogramarCita(idCita, nuevaFecha, nuevaHora);
    }

    public boolean cancelarCita(int idCita, String motivoCancelacion) {
        return citaDAO.cancelarCita(idCita, motivoCancelacion);
    }

    public boolean registrarAgendamientoCita(CitaBean c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.registrarAgendamientoCita.");
    }

    public boolean validarDatosCita(CitaBean c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.validarDatosCita.");
    }

    public boolean existeCruceHorario(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.existeCruceHorario.");
    }

    public CitaBean emitirConfirmacionCita(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.emitirConfirmacionCita.");
    }

    public boolean generarComprobanteCita(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.generarComprobanteCita.");
    }

    public boolean enviarConfirmacion(int idCita, String medio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.enviarConfirmacion.");
    }

    public List<CitaBean> listarCitasAfectadas(int idHorario) {
        return citaDAO.listarPorHorario(idHorario);
    }

    public boolean validarNuevoHorario(int idCita, int idHorarioDestino) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.validarNuevoHorario.");
    }

    public boolean reprogramarCita(ReprogramacionBean cambio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaServiceImp.reprogramarCita.");
    }
}
