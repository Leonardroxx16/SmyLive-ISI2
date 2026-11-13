package pe.com.smylive.bean;

import java.util.Date;

/**
 * ReprogramacionBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Beans <code>AAAAAAGhNAF9Vs0KnEE=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * </ul>
 */
public class ReprogramacionBean {
    private int idReprogramacion;
    private String idLote;
    private int idCita;
    private int idHorarioOrigen;
    private int idHorarioDestino;
    private String motivo;
    private String estado;
    private Date fechaCambio;
    private CitaBean cita;
    private pe.com.smylive.bean.horarios.HorarioBean horarioOrigen;
    private pe.com.smylive.bean.horarios.HorarioBean horarioDestino;

    public ReprogramacionBean() {
    }

    public int getIdReprogramacion() {
        return this.idReprogramacion;
    }

    public void setIdReprogramacion(int idReprogramacion) {
        this.idReprogramacion = idReprogramacion;
    }

    public String getIdLote() {
        return this.idLote;
    }

    public void setIdLote(String idLote) {
        this.idLote = idLote;
    }

    public int getIdCita() {
        return this.idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public int getIdHorarioOrigen() {
        return this.idHorarioOrigen;
    }

    public void setIdHorarioOrigen(int idHorarioOrigen) {
        this.idHorarioOrigen = idHorarioOrigen;
    }

    public int getIdHorarioDestino() {
        return this.idHorarioDestino;
    }

    public void setIdHorarioDestino(int idHorarioDestino) {
        this.idHorarioDestino = idHorarioDestino;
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

    public Date getFechaCambio() {
        return this.fechaCambio;
    }

    public void setFechaCambio(Date fechaCambio) {
        this.fechaCambio = fechaCambio;
    }

    public ReprogramacionBean(int idReprogramacion, String idLote, int idCita, int idHorarioOrigen, int idHorarioDestino, String motivo, String estado, Date fechaCambio, CitaBean cita, pe.com.smylive.bean.horarios.HorarioBean horarioOrigen, pe.com.smylive.bean.horarios.HorarioBean horarioDestino) {
        this.idReprogramacion = idReprogramacion;
        this.idLote = idLote;
        this.idCita = idCita;
        this.idHorarioOrigen = idHorarioOrigen;
        this.idHorarioDestino = idHorarioDestino;
        this.motivo = motivo;
        this.estado = estado;
        this.fechaCambio = fechaCambio;
        this.cita = cita;
        this.horarioOrigen = horarioOrigen;
        this.horarioDestino = horarioDestino;
    }

    public CitaBean getCita() {
        return this.cita;
    }

    public void setCita(CitaBean cita) {
        this.cita = cita;
    }

    public pe.com.smylive.bean.horarios.HorarioBean getHorarioOrigen() {
        return this.horarioOrigen;
    }

    public void setHorarioOrigen(pe.com.smylive.bean.horarios.HorarioBean horarioOrigen) {
        this.horarioOrigen = horarioOrigen;
    }

    public pe.com.smylive.bean.horarios.HorarioBean getHorarioDestino() {
        return this.horarioDestino;
    }

    public void setHorarioDestino(pe.com.smylive.bean.horarios.HorarioBean horarioDestino) {
        this.horarioDestino = horarioDestino;
    }
}
