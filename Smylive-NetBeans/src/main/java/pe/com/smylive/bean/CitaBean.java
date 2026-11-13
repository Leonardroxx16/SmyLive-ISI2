package pe.com.smylive.bean;

import java.util.Date;

/**
 * CitaBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / Beans <code>AAAAAAGhM/eD75jwpRQ=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_EmitirConfirmacionCita <code>AAAAAAGhTV8ZLehTIjE=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Cita para el paciente / Beans <code>AAAAAAGhM9S8t8x9sG0=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarAsistenciaoInasistenciadePaciente <code>AAAAAAGhTKssZS3nWdw=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * <li>Gestion de horarios / Beans <code>AAAAAAGhNAF9Vs0KnEE=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * </ul>
 */
public class CitaBean {
    private int idCita;
    private String codigoCita;
    private Date fechaCita;
    private String horaCita;
    private int duracionEstimada;
    private String estadoCita;
    private String motivoConsulta;
    private String canalReserva;
    private String canalConfirmacion;
    private Date fechaRegistro;
    private int idPaciente;
    private int idPersonalMedico;
    private int idSede;
    private int idProfesional;
    private int idHorario;
    private String motivo;
    private String estado;
    private String contactoPaciente;
    private pe.com.smylive.bean.horarios.HorarioBean turno;

    public CitaBean() {
    }

    public CitaBean(int idCita, String codigoCita, Date fechaCita, String horaCita, String estadoCita, int idPaciente, int idPersonalMedico) {
        this.idCita = idCita;
        this.codigoCita = codigoCita;
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
        this.estadoCita = estadoCita;
        this.idPaciente = idPaciente;
        this.idPersonalMedico = idPersonalMedico;
    }

    public int getIdCita() {
        return this.idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public String getCodigoCita() {
        return this.codigoCita;
    }

    public void setCodigoCita(String codigoCita) {
        this.codigoCita = codigoCita;
    }

    public Date getFechaCita() {
        return this.fechaCita;
    }

    public void setFechaCita(Date fechaCita) {
        this.fechaCita = fechaCita;
    }

    public String getHoraCita() {
        return this.horaCita;
    }

    public void setHoraCita(String horaCita) {
        this.horaCita = horaCita;
    }

    public int getDuracionEstimada() {
        return this.duracionEstimada;
    }

    public void setDuracionEstimada(int duracionEstimada) {
        this.duracionEstimada = duracionEstimada;
    }

    public String getEstadoCita() {
        return this.estadoCita;
    }

    public void setEstadoCita(String estadoCita) {
        this.estadoCita = estadoCita;
    }

    public String getMotivoConsulta() {
        return this.motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public String getCanalReserva() {
        return this.canalReserva;
    }

    public void setCanalReserva(String canalReserva) {
        this.canalReserva = canalReserva;
    }

    public String getCanalConfirmacion() {
        return this.canalConfirmacion;
    }

    public void setCanalConfirmacion(String canalConfirmacion) {
        this.canalConfirmacion = canalConfirmacion;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdPersonalMedico() {
        return this.idPersonalMedico;
    }

    public void setIdPersonalMedico(int idPersonalMedico) {
        this.idPersonalMedico = idPersonalMedico;
    }

    public int getIdSede() {
        return this.idSede;
    }

    public void setIdSede(int idSede) {
        this.idSede = idSede;
    }

    public int getIdProfesional() {
        return this.idProfesional;
    }

    public void setIdProfesional(int idProfesional) {
        this.idProfesional = idProfesional;
    }

    public int getIdHorario() {
        return this.idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

    public String getMotivo() {
        return this.motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getContactoPaciente() {
        return this.contactoPaciente;
    }

    public void setContactoPaciente(String contactoPaciente) {
        this.contactoPaciente = contactoPaciente;
    }

    public CitaBean(int idCita, String codigoCita, Date fechaCita, String horaCita, int duracionEstimada, String estadoCita, String motivoConsulta, String canalReserva, String canalConfirmacion, Date fechaRegistro, int idPaciente, int idPersonalMedico, int idSede, int idProfesional, int idHorario, String motivo, String estado, String contactoPaciente, pe.com.smylive.bean.horarios.HorarioBean turno) {
        this.idCita = idCita;
        this.codigoCita = codigoCita;
        this.fechaCita = fechaCita;
        this.horaCita = horaCita;
        this.duracionEstimada = duracionEstimada;
        this.estadoCita = estadoCita;
        this.motivoConsulta = motivoConsulta;
        this.canalReserva = canalReserva;
        this.canalConfirmacion = canalConfirmacion;
        this.fechaRegistro = fechaRegistro;
        this.idPaciente = idPaciente;
        this.idPersonalMedico = idPersonalMedico;
        this.idSede = idSede;
        this.idProfesional = idProfesional;
        this.idHorario = idHorario;
        this.motivo = motivo;
        this.estado = estado;
        this.contactoPaciente = contactoPaciente;
        this.turno = turno;
    }

    public Date getFechaRegistro() {
        return this.fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public pe.com.smylive.bean.horarios.HorarioBean getTurno() {
        return this.turno;
    }

    public void setTurno(pe.com.smylive.bean.horarios.HorarioBean turno) {
        this.turno = turno;
    }
}
