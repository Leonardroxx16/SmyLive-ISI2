package pe.com.smylive.bean;

import java.util.Date;

/**
 * PlanTratamientoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Beans <code>AAAAAAGhM9y2HuhyNuw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 */
public class PlanTratamientoBean {
    private int idPlanTratamiento;
    private String codigoPlan;
    private Date fechaCreacion;
    private String diagnosticoCasoClinico;
    private double costoTotal;
    private boolean requiereLaboratorioAditamento;
    private double montoAdelanto50;
    private String estadoPlan;
    private Date fechaAceptacion;
    private int idHistoriaClinica;
    private int idPaciente;
    private int idOdontologa;

    public PlanTratamientoBean() {
    }

    public PlanTratamientoBean(int idPlanTratamiento, String codigoPlan, String diagnosticoCasoClinico, double costoTotal, String estadoPlan, int idPaciente) {
        this.idPlanTratamiento = idPlanTratamiento;
        this.codigoPlan = codigoPlan;
        this.diagnosticoCasoClinico = diagnosticoCasoClinico;
        this.costoTotal = costoTotal;
        this.estadoPlan = estadoPlan;
        this.idPaciente = idPaciente;
    }

    public int getIdPlanTratamiento() {
        return this.idPlanTratamiento;
    }

    public void setIdPlanTratamiento(int idPlanTratamiento) {
        this.idPlanTratamiento = idPlanTratamiento;
    }

    public String getCodigoPlan() {
        return this.codigoPlan;
    }

    public void setCodigoPlan(String codigoPlan) {
        this.codigoPlan = codigoPlan;
    }

    public Date getFechaCreacion() {
        return this.fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getDiagnosticoCasoClinico() {
        return this.diagnosticoCasoClinico;
    }

    public void setDiagnosticoCasoClinico(String diagnosticoCasoClinico) {
        this.diagnosticoCasoClinico = diagnosticoCasoClinico;
    }

    public double getCostoTotal() {
        return this.costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }

    public boolean isRequiereLaboratorioAditamento() {
        return this.requiereLaboratorioAditamento;
    }

    public void setRequiereLaboratorioAditamento(boolean requiereLaboratorioAditamento) {
        this.requiereLaboratorioAditamento = requiereLaboratorioAditamento;
    }

    public double getMontoAdelanto50() {
        return this.montoAdelanto50;
    }

    public void setMontoAdelanto50(double montoAdelanto50) {
        this.montoAdelanto50 = montoAdelanto50;
    }

    public String getEstadoPlan() {
        return this.estadoPlan;
    }

    public void setEstadoPlan(String estadoPlan) {
        this.estadoPlan = estadoPlan;
    }

    public Date getFechaAceptacion() {
        return this.fechaAceptacion;
    }

    public void setFechaAceptacion(Date fechaAceptacion) {
        this.fechaAceptacion = fechaAceptacion;
    }

    public int getIdHistoriaClinica() {
        return this.idHistoriaClinica;
    }

    public void setIdHistoriaClinica(int idHistoriaClinica) {
        this.idHistoriaClinica = idHistoriaClinica;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdOdontologa() {
        return this.idOdontologa;
    }

    public void setIdOdontologa(int idOdontologa) {
        this.idOdontologa = idOdontologa;
    }

    public PlanTratamientoBean(int idPlanTratamiento, String codigoPlan, Date fechaCreacion, String diagnosticoCasoClinico, double costoTotal, boolean requiereLaboratorioAditamento, double montoAdelanto50, String estadoPlan, Date fechaAceptacion, int idHistoriaClinica, int idPaciente, int idOdontologa) {
        this.idPlanTratamiento = idPlanTratamiento;
        this.codigoPlan = codigoPlan;
        this.fechaCreacion = fechaCreacion;
        this.diagnosticoCasoClinico = diagnosticoCasoClinico;
        this.costoTotal = costoTotal;
        this.requiereLaboratorioAditamento = requiereLaboratorioAditamento;
        this.montoAdelanto50 = montoAdelanto50;
        this.estadoPlan = estadoPlan;
        this.fechaAceptacion = fechaAceptacion;
        this.idHistoriaClinica = idHistoriaClinica;
        this.idPaciente = idPaciente;
        this.idOdontologa = idOdontologa;
    }

    public boolean getRequiereLaboratorioAditamento() {
        return this.requiereLaboratorioAditamento;
    }
}
