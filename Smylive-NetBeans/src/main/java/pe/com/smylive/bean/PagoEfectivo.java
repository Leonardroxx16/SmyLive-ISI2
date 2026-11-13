package pe.com.smylive.bean;

/**
 * PagoEfectivo.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * </ul>
 */
public class PagoEfectivo extends Pago {
    private double montoRecibido;
    private double vuelto;

    public PagoEfectivo() {
    }

    public PagoEfectivo(double montoRecibido, double vuelto) {
        this.montoRecibido = montoRecibido;
        this.vuelto = vuelto;
    }

    public double getMontoRecibido() {
        return this.montoRecibido;
    }

    public void setMontoRecibido(double montoRecibido) {
        this.montoRecibido = montoRecibido;
    }

    public double getVuelto() {
        return this.vuelto;
    }

    public void setVuelto(double vuelto) {
        this.vuelto = vuelto;
    }
}
