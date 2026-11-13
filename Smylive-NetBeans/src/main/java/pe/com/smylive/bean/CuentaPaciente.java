package pe.com.smylive.bean;

/**
 * CuentaPaciente.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 */
public class CuentaPaciente {
    private int idCuenta;
    private double saldoPendiente;
    private double totalPagado;
    private String estado;

    public CuentaPaciente() {
    }

    public CuentaPaciente(int idCuenta, double saldoPendiente, double totalPagado, String estado) {
        this.idCuenta = idCuenta;
        this.saldoPendiente = saldoPendiente;
        this.totalPagado = totalPagado;
        this.estado = estado;
    }

    public int getIdCuenta() {
        return this.idCuenta;
    }

    public void setIdCuenta(int idCuenta) {
        this.idCuenta = idCuenta;
    }

    public double getSaldoPendiente() {
        return this.saldoPendiente;
    }

    public void setSaldoPendiente(double saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }

    public double getTotalPagado() {
        return this.totalPagado;
    }

    public void setTotalPagado(double totalPagado) {
        this.totalPagado = totalPagado;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
