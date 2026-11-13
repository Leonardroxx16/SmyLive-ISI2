package pe.com.smylive.bean;

import java.util.Date;

/**
 * OrdenPagoAdelantoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Beans <code>AAAAAAGhM9y2HuhyNuw=</code></li>
 * <li>Gestion plan de tratamiento / DC_GenerarOrdenPagoAdelanto(50%) <code>AAAAAAGhTK/Z42QSpcM=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 */
public class OrdenPagoAdelantoBean {
    private int idOrdenPagoAdelanto;
    private String codigoOrden;
    private Date fechaEmision;
    private double montoAdelanto;
    private String concepto;
    private String estadoOrden;
    private int idPlanTratamiento;
    private int idPaciente;

    public OrdenPagoAdelantoBean() {
    }

    public OrdenPagoAdelantoBean(int idOrdenPagoAdelanto, String codigoOrden, double montoAdelanto, String estadoOrden, int idPlanTratamiento) {
        this.idOrdenPagoAdelanto = idOrdenPagoAdelanto;
        this.codigoOrden = codigoOrden;
        this.montoAdelanto = montoAdelanto;
        this.estadoOrden = estadoOrden;
        this.idPlanTratamiento = idPlanTratamiento;
    }

    public int getIdOrdenPagoAdelanto() {
        return this.idOrdenPagoAdelanto;
    }

    public void setIdOrdenPagoAdelanto(int idOrdenPagoAdelanto) {
        this.idOrdenPagoAdelanto = idOrdenPagoAdelanto;
    }

    public String getCodigoOrden() {
        return this.codigoOrden;
    }

    public void setCodigoOrden(String codigoOrden) {
        this.codigoOrden = codigoOrden;
    }

    public Date getFechaEmision() {
        return this.fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getMontoAdelanto() {
        return this.montoAdelanto;
    }

    public void setMontoAdelanto(double montoAdelanto) {
        this.montoAdelanto = montoAdelanto;
    }

    public String getConcepto() {
        return this.concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getEstadoOrden() {
        return this.estadoOrden;
    }

    public void setEstadoOrden(String estadoOrden) {
        this.estadoOrden = estadoOrden;
    }

    public int getIdPlanTratamiento() {
        return this.idPlanTratamiento;
    }

    public void setIdPlanTratamiento(int idPlanTratamiento) {
        this.idPlanTratamiento = idPlanTratamiento;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public OrdenPagoAdelantoBean(int idOrdenPagoAdelanto, String codigoOrden, Date fechaEmision, double montoAdelanto, String concepto, String estadoOrden, int idPlanTratamiento, int idPaciente) {
        this.idOrdenPagoAdelanto = idOrdenPagoAdelanto;
        this.codigoOrden = codigoOrden;
        this.fechaEmision = fechaEmision;
        this.montoAdelanto = montoAdelanto;
        this.concepto = concepto;
        this.estadoOrden = estadoOrden;
        this.idPlanTratamiento = idPlanTratamiento;
        this.idPaciente = idPaciente;
    }
}
