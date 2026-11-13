package pe.com.smylive.bean;

import java.util.Date;

/**
 * ComprobantePago.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * </ul>
 */
public class ComprobantePago {
    private int idComprobante;
    private String tipo;
    private String serie;
    private int numero;
    private Date fechaEmision;
    private double total;
    private String estado;

    public ComprobantePago() {
    }

    public ComprobantePago(int idComprobante, String tipo, String serie, int numero, Date fechaEmision, double total, String estado) {
        this.idComprobante = idComprobante;
        this.tipo = tipo;
        this.serie = serie;
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.total = total;
        this.estado = estado;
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

    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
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

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
