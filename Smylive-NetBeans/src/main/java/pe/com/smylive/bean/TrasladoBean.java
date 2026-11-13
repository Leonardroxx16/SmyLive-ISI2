package pe.com.smylive.bean;

import java.util.Date;

/**
 * TrasladoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Beans <code>AAAAAAGhM+hwP1falCI=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds <code>AAAAAAGhTUuWIbquq+o=</code></li>
 * </ul>
 */
public class TrasladoBean {
    private int idTraslado;
    private Date fechaTraslado;
    private int idInsumo;
    private int idSedeOrigen;
    private int idSedeDestino;
    private int cantidad;
    private String estado;

    public TrasladoBean() {
    }

    public int getIdTraslado() {
        return this.idTraslado;
    }

    public void setIdTraslado(int idTraslado) {
        this.idTraslado = idTraslado;
    }

    public Date getFechaTraslado() {
        return this.fechaTraslado;
    }

    public void setFechaTraslado(Date fechaTraslado) {
        this.fechaTraslado = fechaTraslado;
    }

    public int getIdInsumo() {
        return this.idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public int getIdSedeOrigen() {
        return this.idSedeOrigen;
    }

    public void setIdSedeOrigen(int idSedeOrigen) {
        this.idSedeOrigen = idSedeOrigen;
    }

    public int getIdSedeDestino() {
        return this.idSedeDestino;
    }

    public void setIdSedeDestino(int idSedeDestino) {
        this.idSedeDestino = idSedeDestino;
    }

    public int getCantidad() {
        return this.cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public TrasladoBean(int idTraslado, Date fechaTraslado, int idInsumo, int idSedeOrigen, int idSedeDestino, int cantidad, String estado) {
        this.idTraslado = idTraslado;
        this.fechaTraslado = fechaTraslado;
        this.idInsumo = idInsumo;
        this.idSedeOrigen = idSedeOrigen;
        this.idSedeDestino = idSedeDestino;
        this.cantidad = cantidad;
        this.estado = estado;
    }
}
