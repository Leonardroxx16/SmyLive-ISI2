package pe.com.smylive.bean;

import java.util.Date;

/**
 * DevolucionBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Beans <code>AAAAAAGhM+hwP1falCI=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * </ul>
 */
public class DevolucionBean {
    private int idDevolucion;
    private Date fechaDevolucion;
    private int idRecepcion;
    private int idInsumo;
    private int cantidad;
    private String motivo;

    public DevolucionBean() {
    }

    public int getIdDevolucion() {
        return this.idDevolucion;
    }

    public void setIdDevolucion(int idDevolucion) {
        this.idDevolucion = idDevolucion;
    }

    public Date getFechaDevolucion() {
        return this.fechaDevolucion;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public int getIdRecepcion() {
        return this.idRecepcion;
    }

    public void setIdRecepcion(int idRecepcion) {
        this.idRecepcion = idRecepcion;
    }

    public int getIdInsumo() {
        return this.idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getMotivo() {
        return this.motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public DevolucionBean(int idDevolucion, Date fechaDevolucion, int idRecepcion, int idInsumo, int cantidad, String motivo) {
        this.idDevolucion = idDevolucion;
        this.fechaDevolucion = fechaDevolucion;
        this.idRecepcion = idRecepcion;
        this.idInsumo = idInsumo;
        this.cantidad = cantidad;
        this.motivo = motivo;
    }
}
