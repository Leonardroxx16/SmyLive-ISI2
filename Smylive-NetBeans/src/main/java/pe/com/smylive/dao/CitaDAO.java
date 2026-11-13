package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.CitaBean;

/**
 * CitaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / DAO <code>AAAAAAGhM/d7lpRS8CM=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_EmitirConfirmacionCita <code>AAAAAAGhTV8ZLehTIjE=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Cita para el paciente / DAO <code>AAAAAAGhM9SvEMffFDs=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarAsistenciaoInasistenciadePaciente <code>AAAAAAGhTKssZS3nWdw=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * <li>Gestion de horarios / DAO <code>AAAAAAGhNAF0ZshsFPo=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * </ul>
 */
public class CitaDAO implements ICitaDAO {
    private Connection cn;

    public CitaDAO() {
    }

    @Override
    public boolean registrarCita(CitaBean cita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.registrarCita.");
    }

    @Override
    public CitaBean obtenerCitaPorId(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.obtenerCitaPorId.");
    }

    @Override
    public ArrayList<CitaBean> listarCitasPorPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.listarCitasPorPaciente.");
    }

    @Override
    public ArrayList<CitaBean> listarCitasPorFechaYSede(Date fecha, int idSede) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.listarCitasPorFechaYSede.");
    }

    @Override
    public boolean actualizarEstadoCita(int idCita, String nuevoEstado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.actualizarEstadoCita.");
    }

    @Override
    public boolean reprogramarCita(int idCita, Date nuevaFecha, String nuevaHora) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.reprogramarCita.");
    }

    @Override
    public boolean cancelarCita(int idCita, String motivoCancelacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.cancelarCita.");
    }

    @Override
    public String obtenerUltimoCodigoCita() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.obtenerUltimoCodigoCita.");
    }

    @Override
    public CitaBean buscarCitaPorId(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.buscarCitaPorId.");
    }

    @Override
    public List<CitaBean> listarCitasPorHorario(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.listarCitasPorHorario.");
    }

    @Override
    public CitaBean buscarPorId(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.buscarPorId.");
    }

    @Override
    public List<CitaBean> listarPorHorario(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.listarPorHorario.");
    }

    @Override
    public boolean existeCitaActiva(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.existeCitaActiva.");
    }

    @Override
    public boolean actualizarHorario(int idCita, int idHorarioDestino) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de CitaDAO.actualizarHorario.");
    }
}
