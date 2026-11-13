package pe.com.smylive.bean;

/**
 * PagoTarjeta.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * </ul>
 */
public class PagoTarjeta extends Pago {
    private String tipoTarjeta;
    private String nroOperacion;
    private double recargo;

    public PagoTarjeta() {
    }

    public PagoTarjeta(String tipoTarjeta, String nroOperacion, double recargo) {
        this.tipoTarjeta = tipoTarjeta;
        this.nroOperacion = nroOperacion;
        this.recargo = recargo;
    }

    public String getTipoTarjeta() {
        return this.tipoTarjeta;
    }

    public void setTipoTarjeta(String tipoTarjeta) {
        this.tipoTarjeta = tipoTarjeta;
    }

    public String getNroOperacion() {
        return this.nroOperacion;
    }

    public void setNroOperacion(String nroOperacion) {
        this.nroOperacion = nroOperacion;
    }

    public double getRecargo() {
        return this.recargo;
    }

    public void setRecargo(double recargo) {
        this.recargo = recargo;
    }
}
