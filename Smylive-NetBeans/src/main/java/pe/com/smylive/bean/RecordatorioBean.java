package pe.com.smylive.bean;

import java.util.Date;

/**
 * RecordatorioBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Beans <code>AAAAAAGhM9S8t8x9sG0=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * </ul>
 */
public class RecordatorioBean {
    private int idRecordatorio;
    private Date fechaEnvio;
    private String tipoNotificacion;
    private String canalEnvio;
    private String estadoEnvio;
    private int idCita;

    public RecordatorioBean() {
    }

    public RecordatorioBean(int idRecordatorio, Date fechaEnvio, String tipoNotificacion, String estadoEnvio, int idCita) {
        this.idRecordatorio = idRecordatorio;
        this.fechaEnvio = fechaEnvio;
        this.tipoNotificacion = tipoNotificacion;
        this.estadoEnvio = estadoEnvio;
        this.idCita = idCita;
    }

    public int getIdRecordatorio() {
        return this.idRecordatorio;
    }

    public void setIdRecordatorio(int idRecordatorio) {
        this.idRecordatorio = idRecordatorio;
    }

    public Date getFechaEnvio() {
        return this.fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getTipoNotificacion() {
        return this.tipoNotificacion;
    }

    public void setTipoNotificacion(String tipoNotificacion) {
        this.tipoNotificacion = tipoNotificacion;
    }

    public String getCanalEnvio() {
        return this.canalEnvio;
    }

    public void setCanalEnvio(String canalEnvio) {
        this.canalEnvio = canalEnvio;
    }

    public String getEstadoEnvio() {
        return this.estadoEnvio;
    }

    public void setEstadoEnvio(String estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public int getIdCita() {
        return this.idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public RecordatorioBean(int idRecordatorio, Date fechaEnvio, String tipoNotificacion, String canalEnvio, String estadoEnvio, int idCita) {
        this.idRecordatorio = idRecordatorio;
        this.fechaEnvio = fechaEnvio;
        this.tipoNotificacion = tipoNotificacion;
        this.canalEnvio = canalEnvio;
        this.estadoEnvio = estadoEnvio;
        this.idCita = idCita;
    }
}
