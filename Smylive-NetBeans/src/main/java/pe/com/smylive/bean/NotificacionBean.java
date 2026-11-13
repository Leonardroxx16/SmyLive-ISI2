package pe.com.smylive.bean;

import java.util.Date;

/**
 * NotificacionBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Beans <code>AAAAAAGhNAF9Vs0KnEE=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * </ul>
 */
public class NotificacionBean {
    private int idNotificacion;
    private int idReprogramacion;
    private String destinatario;
    private String mensaje;
    private String estado;
    private Date fechaEnvio;
    private ReprogramacionBean reprogramacion;

    public NotificacionBean() {
    }

    public int getIdNotificacion() {
        return this.idNotificacion;
    }

    public void setIdNotificacion(int idNotificacion) {
        this.idNotificacion = idNotificacion;
    }

    public int getIdReprogramacion() {
        return this.idReprogramacion;
    }

    public void setIdReprogramacion(int idReprogramacion) {
        this.idReprogramacion = idReprogramacion;
    }

    public String getDestinatario() {
        return this.destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getMensaje() {
        return this.mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaEnvio() {
        return this.fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public NotificacionBean(int idNotificacion, int idReprogramacion, String destinatario, String mensaje, String estado, Date fechaEnvio, ReprogramacionBean reprogramacion) {
        this.idNotificacion = idNotificacion;
        this.idReprogramacion = idReprogramacion;
        this.destinatario = destinatario;
        this.mensaje = mensaje;
        this.estado = estado;
        this.fechaEnvio = fechaEnvio;
        this.reprogramacion = reprogramacion;
    }

    public ReprogramacionBean getReprogramacion() {
        return this.reprogramacion;
    }

    public void setReprogramacion(ReprogramacionBean reprogramacion) {
        this.reprogramacion = reprogramacion;
    }
}
