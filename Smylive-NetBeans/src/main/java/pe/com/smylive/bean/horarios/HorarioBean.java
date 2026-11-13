package pe.com.smylive.bean.horarios;

import java.sql.Time;
import java.util.Date;
import pe.com.smylive.bean.ProfesionalBean;

/**
 * HorarioBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Beans <code>AAAAAAGhNAF9Vs0KnEE=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * </ul>
 */
public class HorarioBean {
    private int idHorario;
    private int idProfesional;
    private Date fecha;
    private Time horaInicio;
    private Time horaFin;
    private String estado;
    private String sede;
    private ProfesionalBean profesional;

    public HorarioBean() {
    }

    public int getIdHorario() {
        return this.idHorario;
    }

    public void setIdHorario(int idHorario) {
        this.idHorario = idHorario;
    }

    public int getIdProfesional() {
        return this.idProfesional;
    }

    public void setIdProfesional(int idProfesional) {
        this.idProfesional = idProfesional;
    }

    public Date getFecha() {
        return this.fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Time getHoraInicio() {
        return this.horaInicio;
    }

    public void setHoraInicio(Time horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Time getHoraFin() {
        return this.horaFin;
    }

    public void setHoraFin(Time horaFin) {
        this.horaFin = horaFin;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getSede() {
        return this.sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public HorarioBean(int idHorario, int idProfesional, Date fecha, Time horaInicio, Time horaFin, String estado, String sede, ProfesionalBean profesional) {
        this.idHorario = idHorario;
        this.idProfesional = idProfesional;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estado = estado;
        this.sede = sede;
        this.profesional = profesional;
    }

    public ProfesionalBean getProfesional() {
        return this.profesional;
    }

    public void setProfesional(ProfesionalBean profesional) {
        this.profesional = profesional;
    }
}
