package pe.com.smylive.bean;

/**
 * RecargoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS <code>AAAAAAGhTUZssYntdoU=</code></li>
 * </ul>
 */
public class RecargoBean {
    private int idRecargo;
    private String tipoTarjeta;
    private double porcentaje;
    private double montoBase;
    private double montoRecargo;
    private double totalConRecargo;

    public RecargoBean() {
    }

    public int getIdRecargo() {
        return this.idRecargo;
    }

    public void setIdRecargo(int idRecargo) {
        this.idRecargo = idRecargo;
    }

    public String getTipoTarjeta() {
        return this.tipoTarjeta;
    }

    public void setTipoTarjeta(String tipoTarjeta) {
        this.tipoTarjeta = tipoTarjeta;
    }

    public double getPorcentaje() {
        return this.porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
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

    public RecargoBean(int idRecargo, String tipoTarjeta, double porcentaje, double montoBase, double montoRecargo, double totalConRecargo) {
        this.idRecargo = idRecargo;
        this.tipoTarjeta = tipoTarjeta;
        this.porcentaje = porcentaje;
        this.montoBase = montoBase;
        this.montoRecargo = montoRecargo;
        this.totalConRecargo = totalConRecargo;
    }
}
