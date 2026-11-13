package pe.com.smylive.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.ReprogramacionBean;

/**
 * ICitaService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_EmitirConfirmacionCita <code>AAAAAAGhTV8ZLehTIjE=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Agendar cita / Interfaces <code>AAAAAAGhM/cc/o+yvIg=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarAsistenciaoInasistenciadePaciente <code>AAAAAAGhTKssZS3nWdw=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * <li>Gestion de Cita para el paciente / Interfaces <code>AAAAAAGhM9Q+p8M/+5M=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / Interfaces <code>AAAAAAGhNAFr7sPOEp4=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>ICitaDAO citaDAO, IReservaTurnoDAO reservaDAO</code>.</p>
 */
public interface ICitaService {

    public void registrarCita(CitaBean c);

    public CitaBean consultarCitaPorId(int idCita);

    public ArrayList<CitaBean> consultarCitasPorPaciente(int idPaciente);

    public ArrayList<CitaBean> consultarCitasPorFechaYSede(Date fecha, int idSede);

    public void registrarConfirmacionCita(int idCita, String canalConfirmacion);

    public void registrarAsistencia(int idCita);

    public void registrarInasistencia(int idCita);

    public void reprogramarCita(int idCita, Date nuevaFecha, String nuevaHora);

    public void cancelarCita(int idCita, String motivoCancelacion);

    public List<CitaBean> listarCitasAfectadas(int idHorario);

    public boolean validarNuevoHorario(int idCita, int idHorarioDestino);

    public boolean reprogramarCita(ReprogramacionBean cambio);
}
