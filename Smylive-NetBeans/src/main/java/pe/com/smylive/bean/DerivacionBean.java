package pe.com.smylive.bean;

import java.util.Date;

/**
 * DerivacionBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Beans <code>AAAAAAGhMesygctD+uc=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarDerivacion <code>AAAAAAGhNBZSFujStcw=</code></li>
 * </ul>
 */
public class DerivacionBean {
    private int idDerivacion;
    private String codigoDerivacion;
    private Date fechaDerivacion;
    private String motivoDerivacion;
    private String observaciones;
    private int idPaciente;
    private int idPersonalMedicoOrigen;
    private int idEspecialistaDestino;
    private String estadoDerivacion;

    public DerivacionBean() {
    }

    public int getIdDerivacion() {
        return this.idDerivacion;
    }

    public void setIdDerivacion(int idDerivacion) {
        this.idDerivacion = idDerivacion;
    }

    public String getCodigoDerivacion() {
        return this.codigoDerivacion;
    }

    public void setCodigoDerivacion(String codigoDerivacion) {
        this.codigoDerivacion = codigoDerivacion;
    }

    public Date getFechaDerivacion() {
        return this.fechaDerivacion;
    }

    public void setFechaDerivacion(Date fechaDerivacion) {
        this.fechaDerivacion = fechaDerivacion;
    }

    public String getMotivoDerivacion() {
        return this.motivoDerivacion;
    }

    public void setMotivoDerivacion(String motivoDerivacion) {
        this.motivoDerivacion = motivoDerivacion;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdPersonalMedicoOrigen() {
        return this.idPersonalMedicoOrigen;
    }

    public void setIdPersonalMedicoOrigen(int idPersonalMedicoOrigen) {
        this.idPersonalMedicoOrigen = idPersonalMedicoOrigen;
    }

    public int getIdEspecialistaDestino() {
        return this.idEspecialistaDestino;
    }

    public void setIdEspecialistaDestino(int idEspecialistaDestino) {
        this.idEspecialistaDestino = idEspecialistaDestino;
    }

    public String getEstadoDerivacion() {
        return this.estadoDerivacion;
    }

    public void setEstadoDerivacion(String estadoDerivacion) {
        this.estadoDerivacion = estadoDerivacion;
    }

    public DerivacionBean(int idDerivacion, String codigoDerivacion, Date fechaDerivacion, String motivoDerivacion, String observaciones, int idPaciente, int idPersonalMedicoOrigen, int idEspecialistaDestino, String estadoDerivacion) {
        this.idDerivacion = idDerivacion;
        this.codigoDerivacion = codigoDerivacion;
        this.fechaDerivacion = fechaDerivacion;
        this.motivoDerivacion = motivoDerivacion;
        this.observaciones = observaciones;
        this.idPaciente = idPaciente;
        this.idPersonalMedicoOrigen = idPersonalMedicoOrigen;
        this.idEspecialistaDestino = idEspecialistaDestino;
        this.estadoDerivacion = estadoDerivacion;
    }
}
