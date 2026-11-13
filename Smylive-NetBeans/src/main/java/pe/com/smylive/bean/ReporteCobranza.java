package pe.com.smylive.bean;

import java.util.Date;

/**
 * ReporteCobranza.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * </ul>
 */
public class ReporteCobranza {
    private int idReporte;
    private Date fechaGeneracion;
    private Date fechaInicio;
    private Date fechaFin;
    private double totalCobrado;
    private double totalPendiente;

    public ReporteCobranza() {
    }

    public ReporteCobranza(int idReporte, Date fechaGeneracion, Date fechaInicio, Date fechaFin, double totalCobrado, double totalPendiente) {
        this.idReporte = idReporte;
        this.fechaGeneracion = fechaGeneracion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.totalCobrado = totalCobrado;
        this.totalPendiente = totalPendiente;
    }

    public int getIdReporte() {
        return this.idReporte;
    }

    public void setIdReporte(int idReporte) {
        this.idReporte = idReporte;
    }

    public Date getFechaGeneracion() {
        return this.fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public Date getFechaInicio() {
        return this.fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return this.fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getTotalCobrado() {
        return this.totalCobrado;
    }

    public void setTotalCobrado(double totalCobrado) {
        this.totalCobrado = totalCobrado;
    }

    public double getTotalPendiente() {
        return this.totalPendiente;
    }

    public void setTotalPendiente(double totalPendiente) {
        this.totalPendiente = totalPendiente;
    }
}
