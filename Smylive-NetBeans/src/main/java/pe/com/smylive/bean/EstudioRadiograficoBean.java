package pe.com.smylive.bean;

import java.util.Date;

/**
 * EstudioRadiograficoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Beans <code>AAAAAAGhMesygctD+uc=</code></li>
 * <li>Atencion de consultas externas / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhNBZjB/IO99w=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEstudioRadiografico <code>AAAAAAGhNcRzsXCLMYc=</code></li>
 * <li>Gestion de Historia Clinica / Beans <code>AAAAAAGhM+4Fl28g8Yw=</code></li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhTU7eAcWKnGQ=</code></li>
 * </ul>
 */
public class EstudioRadiograficoBean {
    private int idEstudio;
    private String codigoEstudio;
    private String tipoEstudio;
    private Date fechaEstudio;
    private Date fechaToma;
    private String archivoDigital;
    private String estadoAnonimizado;
    private String observacionesRadiologicas;
    private int idHistoriaClinica;
    private int idDerivacion;
    private int idHistoria;
    private String nombreArchivo;
    private String rutaArchivo;
    private String observacion;

    public EstudioRadiograficoBean() {
    }

    public int getIdEstudio() {
        return this.idEstudio;
    }

    public void setIdEstudio(int idEstudio) {
        this.idEstudio = idEstudio;
    }

    public String getCodigoEstudio() {
        return this.codigoEstudio;
    }

    public void setCodigoEstudio(String codigoEstudio) {
        this.codigoEstudio = codigoEstudio;
    }

    public String getTipoEstudio() {
        return this.tipoEstudio;
    }

    public void setTipoEstudio(String tipoEstudio) {
        this.tipoEstudio = tipoEstudio;
    }

    public Date getFechaToma() {
        return this.fechaToma;
    }

    public void setFechaToma(Date fechaToma) {
        this.fechaToma = fechaToma;
    }

    public String getArchivoDigital() {
        return this.archivoDigital;
    }

    public void setArchivoDigital(String archivoDigital) {
        this.archivoDigital = archivoDigital;
    }

    public String getEstadoAnonimizado() {
        return this.estadoAnonimizado;
    }

    public void setEstadoAnonimizado(String estadoAnonimizado) {
        this.estadoAnonimizado = estadoAnonimizado;
    }

    public String getObservacionesRadiologicas() {
        return this.observacionesRadiologicas;
    }

    public void setObservacionesRadiologicas(String observacionesRadiologicas) {
        this.observacionesRadiologicas = observacionesRadiologicas;
    }

    public int getIdHistoriaClinica() {
        return this.idHistoriaClinica;
    }

    public void setIdHistoriaClinica(int idHistoriaClinica) {
        this.idHistoriaClinica = idHistoriaClinica;
    }

    public int getIdDerivacion() {
        return this.idDerivacion;
    }

    public void setIdDerivacion(int idDerivacion) {
        this.idDerivacion = idDerivacion;
    }

    public int getIdHistoria() {
        return this.idHistoria;
    }

    public void setIdHistoria(int idHistoria) {
        this.idHistoria = idHistoria;
    }

    public Date getFechaEstudio() {
        return this.fechaEstudio;
    }

    public void setFechaEstudio(Date fechaEstudio) {
        this.fechaEstudio = fechaEstudio;
    }

    public String getNombreArchivo() {
        return this.nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getRutaArchivo() {
        return this.rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public String getObservacion() {
        return this.observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public EstudioRadiograficoBean(int idEstudio, String codigoEstudio, String tipoEstudio, Date fechaEstudio, Date fechaToma, String archivoDigital, String estadoAnonimizado, String observacionesRadiologicas, int idHistoriaClinica, int idDerivacion, int idHistoria, String nombreArchivo, String rutaArchivo, String observacion) {
        this.idEstudio = idEstudio;
        this.codigoEstudio = codigoEstudio;
        this.tipoEstudio = tipoEstudio;
        this.fechaEstudio = fechaEstudio;
        this.fechaToma = fechaToma;
        this.archivoDigital = archivoDigital;
        this.estadoAnonimizado = estadoAnonimizado;
        this.observacionesRadiologicas = observacionesRadiologicas;
        this.idHistoriaClinica = idHistoriaClinica;
        this.idDerivacion = idDerivacion;
        this.idHistoria = idHistoria;
        this.nombreArchivo = nombreArchivo;
        this.rutaArchivo = rutaArchivo;
        this.observacion = observacion;
    }
}
