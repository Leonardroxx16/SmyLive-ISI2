package pe.com.smylive.bean;

import java.util.Date;

/**
 * OdontogramaBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Beans <code>AAAAAAGhM9y2HuhyNuw=</code></li>
 * <li>Gestion plan de tratamiento / DC_ActualizarodontogramaEvolucion <code>AAAAAAGhTK+jB1k+p7M=</code></li>
 * <li>Gestion plan de tratamiento / DC_DiagnosticarOdontogramaInicial <code>AAAAAAGhTK+GvU5qrow=</code></li>
 * </ul>
 */
public class OdontogramaBean {
    private int idOdontograma;
    private String tipoOdontograma;
    private Date fechaRegistro;
    private String hallazgosDentales;
    private String observaciones;
    private int idPlanTratamiento;
    private int idHistoriaClinica;

    public OdontogramaBean() {
    }

    public OdontogramaBean(int idOdontograma, String tipoOdontograma, Date fechaRegistro, int idPlanTratamiento) {
        this.idOdontograma = idOdontograma;
        this.tipoOdontograma = tipoOdontograma;
        this.fechaRegistro = fechaRegistro;
        this.idPlanTratamiento = idPlanTratamiento;
    }

    public int getIdOdontograma() {
        return this.idOdontograma;
    }

    public void setIdOdontograma(int idOdontograma) {
        this.idOdontograma = idOdontograma;
    }

    public String getTipoOdontograma() {
        return this.tipoOdontograma;
    }

    public void setTipoOdontograma(String tipoOdontograma) {
        this.tipoOdontograma = tipoOdontograma;
    }

    public Date getFechaRegistro() {
        return this.fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getHallazgosDentales() {
        return this.hallazgosDentales;
    }

    public void setHallazgosDentales(String hallazgosDentales) {
        this.hallazgosDentales = hallazgosDentales;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public int getIdPlanTratamiento() {
        return this.idPlanTratamiento;
    }

    public void setIdPlanTratamiento(int idPlanTratamiento) {
        this.idPlanTratamiento = idPlanTratamiento;
    }

    public int getIdHistoriaClinica() {
        return this.idHistoriaClinica;
    }

    public void setIdHistoriaClinica(int idHistoriaClinica) {
        this.idHistoriaClinica = idHistoriaClinica;
    }

    public OdontogramaBean(int idOdontograma, String tipoOdontograma, Date fechaRegistro, String hallazgosDentales, String observaciones, int idPlanTratamiento, int idHistoriaClinica) {
        this.idOdontograma = idOdontograma;
        this.tipoOdontograma = tipoOdontograma;
        this.fechaRegistro = fechaRegistro;
        this.hallazgosDentales = hallazgosDentales;
        this.observaciones = observaciones;
        this.idPlanTratamiento = idPlanTratamiento;
        this.idHistoriaClinica = idHistoriaClinica;
    }
}
