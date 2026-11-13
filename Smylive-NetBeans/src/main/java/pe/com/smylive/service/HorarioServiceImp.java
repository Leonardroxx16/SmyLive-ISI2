package pe.com.smylive.service;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.BloqueoHorarioBean;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.dao.BloqueoHorarioDAO;
import pe.com.smylive.dao.HorarioDAO;
import pe.com.smylive.dao.ProfesionalDAO;
import pe.com.smylive.util.ValidadorHorario;

/**
 * HorarioServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / Clases <code>AAAAAAGhM/cPbosUOi4=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica <code>AAAAAAGhM/jtrbWzrms=</code></li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno <code>AAAAAAGhTV893fMnbp4=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de horarios / Clases <code>AAAAAAGhNAFe778wFi0=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * </ul>
 */
public class HorarioServiceImp implements IHorarioService {
    private HorarioDAO horarioDAO = new HorarioDAO();
    private ProfesionalDAO profesionalDAO = new ProfesionalDAO();
    private BloqueoHorarioDAO bloqueoDAO = new BloqueoHorarioDAO();
    private ICitaService citaService;
    private ValidadorHorario validador;

    public List<pe.com.smylive.bean.HorarioBean> consultarCalendarioDisponibilidad(Date fecha, int idProfesional) {
        return horarioDAO.listarHorariosDisponibles(fecha, idProfesional);
    }

    public List<pe.com.smylive.bean.HorarioBean> ofrecerHorariosAlternativos(Date fecha, int idProfesional) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.ofrecerHorariosAlternativos.");
    }

    public boolean validarFecha(Date fecha) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.validarFecha.");
    }

    public boolean validarDisponibilidad(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.validarDisponibilidad.");
    }

    public boolean actualizarEstadoHorario(int idHorario, String estado) {
        return horarioDAO.actualizarEstadoHorario(idHorario, estado);
    }

    public boolean bloquearAgendaEmergencia(int idHorario, String motivo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.bloquearAgendaEmergencia.");
    }

    public boolean validarBloqueo(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.validarBloqueo.");
    }

    public List<pe.com.smylive.bean.HorarioBean> gestionarAgendaEspecialistaExterno(int idEspecialista) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.gestionarAgendaEspecialistaExterno.");
    }

    public boolean registrarDisponibilidadExterna(pe.com.smylive.bean.HorarioBean h) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.registrarDisponibilidadExterna.");
    }

    public boolean modificarDisponibilidadExterna(pe.com.smylive.bean.HorarioBean h) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.modificarDisponibilidadExterna.");
    }

    public boolean validarHorario(pe.com.smylive.bean.HorarioBean h) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.validarHorario.");
    }

    @Override
    public List<pe.com.smylive.bean.horarios.HorarioBean> listarAgenda(int idProfesional, Date fechaInicio, Date fechaFin) {
        return horarioDAO.listarPorProfesional(idProfesional, fechaInicio, fechaFin);
    }

    @Override
    public boolean programarAgenda(List<pe.com.smylive.bean.horarios.HorarioBean> horarios) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.programarAgenda.");
    }

    @Override
    public boolean validarDisponibilidad(pe.com.smylive.bean.horarios.HorarioBean horario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.validarDisponibilidad.");
    }

    @Override
    public List<CitaBean> verificarCitasAfectadas(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.verificarCitasAfectadas.");
    }

    @Override
    public boolean modificarHorario(pe.com.smylive.bean.horarios.HorarioBean horario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.modificarHorario.");
    }

    @Override
    public boolean bloquearTurno(BloqueoHorarioBean bloqueo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.bloquearTurno.");
    }

    @Override
    public boolean actualizarDisponibilidad(int idHorario, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HorarioServiceImp.actualizarDisponibilidad.");
    }
}
