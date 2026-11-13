package pe.com.smylive.bean;

import java.util.Date;

/**
 * ComprobantePagoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Beans <code>AAAAAAGhM+hwP1falCI=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago <code>AAAAAAGhTUtzBK/at9E=</code></li>
 * </ul>
 */
public class ComprobantePagoBean {
    private int idComprobante;
    private String tipo;
    private String serie;
    private String numero;
    private Date fechaEmision;
    private double monto;
    private int idOrdenCompra;

    public ComprobantePagoBean() {
    }

    public int getIdComprobante() {
        return this.idComprobante;
    }

    public void setIdComprobante(int idComprobante) {
        this.idComprobante = idComprobante;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getSerie() {
        return this.serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getNumero() {
        return this.numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Date getFechaEmision() {
        return this.fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getMonto() {
        return this.monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public int getIdOrdenCompra() {
        return this.idOrdenCompra;
    }

    public void setIdOrdenCompra(int idOrdenCompra) {
        this.idOrdenCompra = idOrdenCompra;
    }

    public ComprobantePagoBean(int idComprobante, String tipo, String serie, String numero, Date fechaEmision, double monto, int idOrdenCompra) {
        this.idComprobante = idComprobante;
        this.tipo = tipo;
        this.serie = serie;
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.monto = monto;
        this.idOrdenCompra = idOrdenCompra;
    }
}
