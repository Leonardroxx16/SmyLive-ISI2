package pe.com.smylive.bean;

import java.util.Date;

/**
 * PresupuestoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Beans <code>AAAAAAGhM9y2HuhyNuw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPresupuestoProcedimientos <code>AAAAAAGhTK+V31PUD8c=</code></li>
 * </ul>
 */
public class PresupuestoBean {
    private int idPresupuesto;
    private String codigoPresupuesto;
    private Date fechaEmision;
    private double subtotalProcedimientos;
    private double costoAditamentosLaboratorio;
    private double costoTotalEstimado;
    private double adelantoRequerido50;
    private String estadoPresupuesto;
    private int idPlanTratamiento;

    public PresupuestoBean() {
    }

    public PresupuestoBean(int idPresupuesto, String codigoPresupuesto, double costoTotalEstimado, double adelantoRequerido50, String estadoPresupuesto) {
        this.idPresupuesto = idPresupuesto;
        this.codigoPresupuesto = codigoPresupuesto;
        this.costoTotalEstimado = costoTotalEstimado;
        this.adelantoRequerido50 = adelantoRequerido50;
        this.estadoPresupuesto = estadoPresupuesto;
    }

    public int getIdPresupuesto() {
        return this.idPresupuesto;
    }

    public void setIdPresupuesto(int idPresupuesto) {
        this.idPresupuesto = idPresupuesto;
    }

    public String getCodigoPresupuesto() {
        return this.codigoPresupuesto;
    }

    public void setCodigoPresupuesto(String codigoPresupuesto) {
        this.codigoPresupuesto = codigoPresupuesto;
    }

    public Date getFechaEmision() {
        return this.fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getSubtotalProcedimientos() {
        return this.subtotalProcedimientos;
    }

    public void setSubtotalProcedimientos(double subtotalProcedimientos) {
        this.subtotalProcedimientos = subtotalProcedimientos;
    }

    public double getCostoAditamentosLaboratorio() {
        return this.costoAditamentosLaboratorio;
    }

    public void setCostoAditamentosLaboratorio(double costoAditamentosLaboratorio) {
        this.costoAditamentosLaboratorio = costoAditamentosLaboratorio;
    }

    public double getCostoTotalEstimado() {
        return this.costoTotalEstimado;
    }

    public void setCostoTotalEstimado(double costoTotalEstimado) {
        this.costoTotalEstimado = costoTotalEstimado;
    }

    public double getAdelantoRequerido50() {
        return this.adelantoRequerido50;
    }

    public void setAdelantoRequerido50(double adelantoRequerido50) {
        this.adelantoRequerido50 = adelantoRequerido50;
    }

    public String getEstadoPresupuesto() {
        return this.estadoPresupuesto;
    }

    public void setEstadoPresupuesto(String estadoPresupuesto) {
        this.estadoPresupuesto = estadoPresupuesto;
    }

    public int getIdPlanTratamiento() {
        return this.idPlanTratamiento;
    }

    public void setIdPlanTratamiento(int idPlanTratamiento) {
        this.idPlanTratamiento = idPlanTratamiento;
    }

    public PresupuestoBean(int idPresupuesto, String codigoPresupuesto, Date fechaEmision, double subtotalProcedimientos, double costoAditamentosLaboratorio, double costoTotalEstimado, double adelantoRequerido50, String estadoPresupuesto, int idPlanTratamiento) {
        this.idPresupuesto = idPresupuesto;
        this.codigoPresupuesto = codigoPresupuesto;
        this.fechaEmision = fechaEmision;
        this.subtotalProcedimientos = subtotalProcedimientos;
        this.costoAditamentosLaboratorio = costoAditamentosLaboratorio;
        this.costoTotalEstimado = costoTotalEstimado;
        this.adelantoRequerido50 = adelantoRequerido50;
        this.estadoPresupuesto = estadoPresupuesto;
        this.idPlanTratamiento = idPlanTratamiento;
    }
}
