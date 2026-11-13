package pe.com.smylive.bean;

/**
 * DetallePlanTratamientoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Beans <code>AAAAAAGhM9y2HuhyNuw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * </ul>
 */
public class DetallePlanTratamientoBean {
    private int idDetallePlan;
    private int idPlanTratamiento;
    private int idProcedimiento;
    private String nombreProcedimiento;
    private String piezaDental;
    private double costoProcedimiento;
    private int numeroSesionesEstimadas;
    private int sesionesEjecutadas;
    private String estadoProcedimiento;

    public DetallePlanTratamientoBean() {
    }

    public DetallePlanTratamientoBean(int idDetallePlan, int idPlanTratamiento, String nombreProcedimiento, String piezaDental, double costoProcedimiento) {
        this.idDetallePlan = idDetallePlan;
        this.idPlanTratamiento = idPlanTratamiento;
        this.nombreProcedimiento = nombreProcedimiento;
        this.piezaDental = piezaDental;
        this.costoProcedimiento = costoProcedimiento;
    }

    public int getIdDetallePlan() {
        return this.idDetallePlan;
    }

    public void setIdDetallePlan(int idDetallePlan) {
        this.idDetallePlan = idDetallePlan;
    }

    public int getIdPlanTratamiento() {
        return this.idPlanTratamiento;
    }

    public void setIdPlanTratamiento(int idPlanTratamiento) {
        this.idPlanTratamiento = idPlanTratamiento;
    }

    public int getIdProcedimiento() {
        return this.idProcedimiento;
    }

    public void setIdProcedimiento(int idProcedimiento) {
        this.idProcedimiento = idProcedimiento;
    }

    public String getNombreProcedimiento() {
        return this.nombreProcedimiento;
    }

    public void setNombreProcedimiento(String nombreProcedimiento) {
        this.nombreProcedimiento = nombreProcedimiento;
    }

    public String getPiezaDental() {
        return this.piezaDental;
    }

    public void setPiezaDental(String piezaDental) {
        this.piezaDental = piezaDental;
    }

    public double getCostoProcedimiento() {
        return this.costoProcedimiento;
    }

    public void setCostoProcedimiento(double costoProcedimiento) {
        this.costoProcedimiento = costoProcedimiento;
    }

    public int getNumeroSesionesEstimadas() {
        return this.numeroSesionesEstimadas;
    }

    public void setNumeroSesionesEstimadas(int numeroSesionesEstimadas) {
        this.numeroSesionesEstimadas = numeroSesionesEstimadas;
    }

    public int getSesionesEjecutadas() {
        return this.sesionesEjecutadas;
    }

    public void setSesionesEjecutadas(int sesionesEjecutadas) {
        this.sesionesEjecutadas = sesionesEjecutadas;
    }

    public String getEstadoProcedimiento() {
        return this.estadoProcedimiento;
    }

    public void setEstadoProcedimiento(String estadoProcedimiento) {
        this.estadoProcedimiento = estadoProcedimiento;
    }

    public DetallePlanTratamientoBean(int idDetallePlan, int idPlanTratamiento, int idProcedimiento, String nombreProcedimiento, String piezaDental, double costoProcedimiento, int numeroSesionesEstimadas, int sesionesEjecutadas, String estadoProcedimiento) {
        this.idDetallePlan = idDetallePlan;
        this.idPlanTratamiento = idPlanTratamiento;
        this.idProcedimiento = idProcedimiento;
        this.nombreProcedimiento = nombreProcedimiento;
        this.piezaDental = piezaDental;
        this.costoProcedimiento = costoProcedimiento;
        this.numeroSesionesEstimadas = numeroSesionesEstimadas;
        this.sesionesEjecutadas = sesionesEjecutadas;
        this.estadoProcedimiento = estadoProcedimiento;
    }
}
