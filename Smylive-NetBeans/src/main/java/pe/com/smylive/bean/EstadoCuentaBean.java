package pe.com.smylive.bean;

/**
 * EstadoCuentaBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * </ul>
 */
public class EstadoCuentaBean {
    private int idEstadoCuenta;
    private int idPaciente;
    private double totalTratamiento;
    private double totalPagado;
    private double saldoPendiente;

    public EstadoCuentaBean() {
    }

    public int getIdEstadoCuenta() {
        return this.idEstadoCuenta;
    }

    public void setIdEstadoCuenta(int idEstadoCuenta) {
        this.idEstadoCuenta = idEstadoCuenta;
    }

    public int getIdPaciente() {
        return this.idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public double getTotalTratamiento() {
        return this.totalTratamiento;
    }

    public void setTotalTratamiento(double totalTratamiento) {
        this.totalTratamiento = totalTratamiento;
    }

    public double getTotalPagado() {
        return this.totalPagado;
    }

    public void setTotalPagado(double totalPagado) {
        this.totalPagado = totalPagado;
    }

    public double getSaldoPendiente() {
        return this.saldoPendiente;
    }

    public void setSaldoPendiente(double saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }

    public EstadoCuentaBean(int idEstadoCuenta, int idPaciente, double totalTratamiento, double totalPagado, double saldoPendiente) {
        this.idEstadoCuenta = idEstadoCuenta;
        this.idPaciente = idPaciente;
        this.totalTratamiento = totalTratamiento;
        this.totalPagado = totalPagado;
        this.saldoPendiente = saldoPendiente;
    }
}
