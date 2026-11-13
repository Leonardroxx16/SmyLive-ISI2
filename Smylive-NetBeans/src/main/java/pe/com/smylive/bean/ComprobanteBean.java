package pe.com.smylive.bean;

import java.util.Date;

/**
 * ComprobanteBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTWJj6RkR8lY=</code></li>
 * </ul>
 */
public class ComprobanteBean {
    private int idComprobante;
    private String serie;
    private int numero;
    private String tipo;
    private Date fechaEmision;
    private double total;
    private int idPago;

    public ComprobanteBean() {
    }

    public int getIdComprobante() {
        return this.idComprobante;
    }

    public void setIdComprobante(int idComprobante) {
        this.idComprobante = idComprobante;
    }

    public String getSerie() {
        return this.serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Date getFechaEmision() {
        return this.fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getTotal() {
        return this.total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public int getIdPago() {
        return this.idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public ComprobanteBean(int idComprobante, String serie, int numero, String tipo, Date fechaEmision, double total, int idPago) {
        this.idComprobante = idComprobante;
        this.serie = serie;
        this.numero = numero;
        this.tipo = tipo;
        this.fechaEmision = fechaEmision;
        this.total = total;
        this.idPago = idPago;
    }
}
