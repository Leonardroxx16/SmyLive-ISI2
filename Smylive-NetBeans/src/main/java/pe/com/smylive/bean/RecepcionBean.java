package pe.com.smylive.bean;

import java.util.Date;

/**
 * RecepcionBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Beans <code>AAAAAAGhM+hwP1falCI=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * </ul>
 */
public class RecepcionBean {
    private int idRecepcion;
    private Date fechaRecepcion;
    private int idOrdenCompra;
    private int cantidadRecibida;
    private String observacion;
    private String estado;

    public RecepcionBean() {
    }

    public int getIdRecepcion() {
        return this.idRecepcion;
    }

    public void setIdRecepcion(int idRecepcion) {
        this.idRecepcion = idRecepcion;
    }

    public Date getFechaRecepcion() {
        return this.fechaRecepcion;
    }

    public void setFechaRecepcion(Date fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public int getIdOrdenCompra() {
        return this.idOrdenCompra;
    }

    public void setIdOrdenCompra(int idOrdenCompra) {
        this.idOrdenCompra = idOrdenCompra;
    }

    public int getCantidadRecibida() {
        return this.cantidadRecibida;
    }

    public void setCantidadRecibida(int cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    public String getObservacion() {
        return this.observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public RecepcionBean(int idRecepcion, Date fechaRecepcion, int idOrdenCompra, int cantidadRecibida, String observacion, String estado) {
        this.idRecepcion = idRecepcion;
        this.fechaRecepcion = fechaRecepcion;
        this.idOrdenCompra = idOrdenCompra;
        this.cantidadRecibida = cantidadRecibida;
        this.observacion = observacion;
        this.estado = estado;
    }
}
