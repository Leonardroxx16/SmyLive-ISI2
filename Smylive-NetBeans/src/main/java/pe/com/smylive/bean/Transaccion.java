package pe.com.smylive.bean;

import java.util.Date;

/**
 * Transaccion.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Beans <code>AAAAAAGhM9/eZwkDLrM=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 */
public class Transaccion {
    private int idTransaccion;
    private Date fecha;
    private double monto;
    private String tipo;
    private String metodoPago;
    private String estado;

    public Transaccion() {
    }

    public Transaccion(int idTransaccion, Date fecha, double monto, String tipo, String metodoPago, String estado) {
        this.idTransaccion = idTransaccion;
        this.fecha = fecha;
        this.monto = monto;
        this.tipo = tipo;
        this.metodoPago = metodoPago;
        this.estado = estado;
    }

    public int getIdTransaccion() {
        return this.idTransaccion;
    }

    public void setIdTransaccion(int idTransaccion) {
        this.idTransaccion = idTransaccion;
    }

    public Date getFecha() {
        return this.fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public double getMonto() {
        return this.monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getTipo() {
        return this.tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMetodoPago() {
        return this.metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
