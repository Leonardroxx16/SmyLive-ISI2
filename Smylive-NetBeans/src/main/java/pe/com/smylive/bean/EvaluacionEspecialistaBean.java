package pe.com.smylive.bean;

import java.util.Date;

/**
 * EvaluacionEspecialistaBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Beans <code>AAAAAAGhMesygctD+uc=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEvaluacion <code>AAAAAAGhNBZbR+1wqQI=</code></li>
 * </ul>
 */
public class EvaluacionEspecialistaBean {
    private int idEvaluacion;
    private String codigoEvaluacion;
    private Date fechaEvaluacion;
    private String diagnosticoEspecializado;
    private String tratamientoSugerido;
    private int idDerivacion;
    private int idEspecialista;

    public EvaluacionEspecialistaBean() {
    }

    public int getIdEvaluacion() {
        return this.idEvaluacion;
    }

    public void setIdEvaluacion(int idEvaluacion) {
        this.idEvaluacion = idEvaluacion;
    }

    public String getCodigoEvaluacion() {
        return this.codigoEvaluacion;
    }

    public void setCodigoEvaluacion(String codigoEvaluacion) {
        this.codigoEvaluacion = codigoEvaluacion;
    }

    public Date getFechaEvaluacion() {
        return this.fechaEvaluacion;
    }

    public void setFechaEvaluacion(Date fechaEvaluacion) {
        this.fechaEvaluacion = fechaEvaluacion;
    }

    public String getDiagnosticoEspecializado() {
        return this.diagnosticoEspecializado;
    }

    public void setDiagnosticoEspecializado(String diagnosticoEspecializado) {
        this.diagnosticoEspecializado = diagnosticoEspecializado;
    }

    public String getTratamientoSugerido() {
        return this.tratamientoSugerido;
    }

    public void setTratamientoSugerido(String tratamientoSugerido) {
        this.tratamientoSugerido = tratamientoSugerido;
    }

    public int getIdDerivacion() {
        return this.idDerivacion;
    }

    public void setIdDerivacion(int idDerivacion) {
        this.idDerivacion = idDerivacion;
    }

    public int getIdEspecialista() {
        return this.idEspecialista;
    }

    public void setIdEspecialista(int idEspecialista) {
        this.idEspecialista = idEspecialista;
    }

    public EvaluacionEspecialistaBean(int idEvaluacion, String codigoEvaluacion, Date fechaEvaluacion, String diagnosticoEspecializado, String tratamientoSugerido, int idDerivacion, int idEspecialista) {
        this.idEvaluacion = idEvaluacion;
        this.codigoEvaluacion = codigoEvaluacion;
        this.fechaEvaluacion = fechaEvaluacion;
        this.diagnosticoEspecializado = diagnosticoEspecializado;
        this.tratamientoSugerido = tratamientoSugerido;
        this.idDerivacion = idDerivacion;
        this.idEspecialista = idEspecialista;
    }
}
