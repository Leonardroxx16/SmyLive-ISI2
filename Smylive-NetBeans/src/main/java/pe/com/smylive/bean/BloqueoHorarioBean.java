package pe.com.smylive.bean;

import java.util.Date;

/**
 * BloqueoHorarioBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Beans <code>AAAAAAGhNAF9Vs0KnEE=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * </ul>
 */
public class BloqueoHorarioBean {
    private int idBloqueo;
    private int idHorario;
    private String motivo;
    private Date fechaRegistro;
    private int idResponsable;
    private pe.com.smylive.bean.horarios.HorarioBean turnoBloqueado;

    public BloqueoHorarioBean() {
    }

    public int getIdBloqueo() {
        return this.idBloqueo;
    }

    public void setIdBloqueo(int idBloqueo) {
        this.idBloqueo = idBloqueo;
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

    public Date getFechaRegistro() {
        return this.fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdResponsable() {
        return this.idResponsable;
    }

    public void setIdResponsable(int idResponsable) {
        this.idResponsable = idResponsable;
    }

    public BloqueoHorarioBean(int idBloqueo, int idHorario, String motivo, Date fechaRegistro, int idResponsable, pe.com.smylive.bean.horarios.HorarioBean turnoBloqueado) {
        this.idBloqueo = idBloqueo;
        this.idHorario = idHorario;
        this.motivo = motivo;
        this.fechaRegistro = fechaRegistro;
        this.idResponsable = idResponsable;
        this.turnoBloqueado = turnoBloqueado;
    }

    public pe.com.smylive.bean.horarios.HorarioBean getTurnoBloqueado() {
        return this.turnoBloqueado;
    }

    public void setTurnoBloqueado(pe.com.smylive.bean.horarios.HorarioBean turnoBloqueado) {
        this.turnoBloqueado = turnoBloqueado;
    }
}
