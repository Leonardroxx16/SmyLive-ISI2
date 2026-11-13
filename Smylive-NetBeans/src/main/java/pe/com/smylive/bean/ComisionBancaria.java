package pe.com.smylive.bean;

/**
 * ComisionBancaria.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * </ul>
 */
public class ComisionBancaria {
    private int idComision;
    private String tipoTarjeta;
    private double porcentaje;
    private double montoFijo;
    private boolean vigente;

    public ComisionBancaria() {
    }

    public ComisionBancaria(int idComision, String tipoTarjeta, double porcentaje, double montoFijo, boolean vigente) {
        this.idComision = idComision;
        this.tipoTarjeta = tipoTarjeta;
        this.porcentaje = porcentaje;
        this.montoFijo = montoFijo;
        this.vigente = vigente;
    }

    public int getIdComision() {
        return this.idComision;
    }

    public void setIdComision(int idComision) {
        this.idComision = idComision;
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

    public double getMontoFijo() {
        return this.montoFijo;
    }

    public void setMontoFijo(double montoFijo) {
        this.montoFijo = montoFijo;
    }

    public boolean getVigente() {
        return this.vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }
}
