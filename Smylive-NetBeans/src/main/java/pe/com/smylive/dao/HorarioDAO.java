package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.Date;
import java.util.List;

/**
 * HorarioDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / DAO <code>AAAAAAGhM/d7lpRS8CM=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica <code>AAAAAAGhM/jtrbWzrms=</code></li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno <code>AAAAAAGhTV893fMnbp4=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de horarios / DAO <code>AAAAAAGhNAF0ZshsFPo=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * </ul>
 */
public class HorarioDAO {
    private Connection cn;

    public List<pe.com.smylive.bean.HorarioBean> listarHorariosDisponibles(Date fecha, int idProfesional) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.listarHorariosDisponibles.");
    }

    public List<pe.com.smylive.bean.HorarioBean> listarHorariosPorProfesional(int idProfesional) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.listarHorariosPorProfesional.");
    }

    public pe.com.smylive.bean.HorarioBean buscarHorarioPorId(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.buscarHorarioPorId.");
    }

    public boolean actualizarEstadoHorario(int idHorario, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.actualizarEstadoHorario.");
    }

    public List<pe.com.smylive.bean.HorarioBean> listarHorariosPorEspecialista(int idEspecialista) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.listarHorariosPorEspecialista.");
    }

    public boolean registrarHorario(pe.com.smylive.bean.HorarioBean h) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.registrarHorario.");
    }

    public boolean modificarHorario(pe.com.smylive.bean.HorarioBean h) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.modificarHorario.");
    }

    public List<pe.com.smylive.bean.horarios.HorarioBean> listarPorProfesional(int idProfesional, Date inicio, Date fin) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.listarPorProfesional.");
    }

    public pe.com.smylive.bean.horarios.HorarioBean buscarPorId(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.buscarPorId.");
    }

    public boolean existeSolapamiento(pe.com.smylive.bean.horarios.HorarioBean horario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.existeSolapamiento.");
    }

    public boolean insertar(pe.com.smylive.bean.horarios.HorarioBean horario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.insertar.");
    }

    public boolean actualizar(pe.com.smylive.bean.horarios.HorarioBean horario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.actualizar.");
    }

    public boolean actualizarEstado(int idHorario, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.actualizarEstado.");
    }

    public List<pe.com.smylive.bean.horarios.HorarioBean> listarDisponibles(int idProfesional, Date fecha) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioDAO.listarDisponibles.");
    }
}
