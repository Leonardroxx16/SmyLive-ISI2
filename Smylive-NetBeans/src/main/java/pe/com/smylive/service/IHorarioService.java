package pe.com.smylive.service;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.BloqueoHorarioBean;
import pe.com.smylive.bean.CitaBean;

/**
 * IHorarioService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica <code>AAAAAAGhM/jtrbWzrms=</code></li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno <code>AAAAAAGhTV893fMnbp4=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Agendar cita / Interfaces <code>AAAAAAGhM/cc/o+yvIg=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * <li>Gestion de horarios / Interfaces <code>AAAAAAGhNAFr7sPOEp4=</code></li>
 * </ul>
 */
public interface IHorarioService {

    public List<pe.com.smylive.bean.horarios.HorarioBean> listarAgenda(int idProfesional, Date fechaInicio, Date fechaFin);

    public boolean programarAgenda(List<pe.com.smylive.bean.horarios.HorarioBean> horarios);

    public boolean validarDisponibilidad(pe.com.smylive.bean.horarios.HorarioBean horario);

    public List<CitaBean> verificarCitasAfectadas(int idHorario);

    public boolean modificarHorario(pe.com.smylive.bean.horarios.HorarioBean horario);

    public boolean bloquearTurno(BloqueoHorarioBean bloqueo);

    public boolean actualizarDisponibilidad(int idHorario, String estado);
}
