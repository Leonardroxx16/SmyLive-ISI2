package pe.com.smylive.bean;

/**
 * RecargoComision.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * </ul>
 */
public class RecargoComision {
    private double montoBase;
    private double montoRecargo;
    private double totalConRecargo;

    public RecargoComision() {
    }

    public RecargoComision(double montoBase, double montoRecargo, double totalConRecargo) {
        this.montoBase = montoBase;
        this.montoRecargo = montoRecargo;
        this.totalConRecargo = totalConRecargo;
    }

    public double getMontoBase() {
        return this.montoBase;
    }

    public void setMontoBase(double montoBase) {
        this.montoBase = montoBase;
    }

    public double getMontoRecargo() {
        return this.montoRecargo;
    }

    public void setMontoRecargo(double montoRecargo) {
        this.montoRecargo = montoRecargo;
    }

    public double getTotalConRecargo() {
        return this.totalConRecargo;
    }

    public void setTotalConRecargo(double totalConRecargo) {
        this.totalConRecargo = totalConRecargo;
    }
}
