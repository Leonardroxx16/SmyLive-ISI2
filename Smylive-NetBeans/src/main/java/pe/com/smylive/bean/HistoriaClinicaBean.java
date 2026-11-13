package pe.com.smylive.bean;

import java.util.Date;

/**
 * HistoriaClinicaBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Beans <code>AAAAAAGhM+4Fl28g8Yw=</code></li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhTU7eAcWKnGQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica <code>AAAAAAGhTU7wgcr0UiY=</code></li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica <code>AAAAAAGhM/DPhoGbobw=</code></li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha <code>AAAAAAGhTU8C2NBeUkQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 */
public class HistoriaClinicaBean {
    private int idHistoria;
    private String nroHistoria;
    private Date fechaApertura;
    private int idPaciente;
    private String dniPaciente;
    private String nombrePaciente;
    private String estado;

    public HistoriaClinicaBean() {
    }

    public int getIdHistoria() {
        return this.idHistoria;
    }

    public void setIdHistoria(int idHistoria) {
        this.idHistoria = idHistoria;
    }

    public String getNroHistoria() {
        return this.nroHistoria;
    }

    public void setNroHistoria(String nroHistoria) {
        this.nroHistoria = nroHistoria;
    }

    public Date getFechaApertura() {
        return this.fechaApertura;
    }

    public void setFechaApertura(Date fechaApertura) {
        this.fechaApertura = fechaApertura;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public String getDniPaciente() {
        return this.dniPaciente;
    }

    public void setDniPaciente(String dniPaciente) {
        this.dniPaciente = dniPaciente;
    }

    public String getNombrePaciente() {
        return this.nombrePaciente;
    }

    public void setNombrePaciente(String nombrePaciente) {
        this.nombrePaciente = nombrePaciente;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public HistoriaClinicaBean(int idHistoria, String nroHistoria, Date fechaApertura, int idPaciente, String dniPaciente, String nombrePaciente, String estado) {
        this.idHistoria = idHistoria;
        this.nroHistoria = nroHistoria;
        this.fechaApertura = fechaApertura;
        this.idPaciente = idPaciente;
        this.dniPaciente = dniPaciente;
        this.nombrePaciente = nombrePaciente;
        this.estado = estado;
    }
}
