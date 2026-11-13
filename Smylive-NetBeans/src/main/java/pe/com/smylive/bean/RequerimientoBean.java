package pe.com.smylive.bean;

import java.util.Date;

/**
 * RequerimientoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Beans <code>AAAAAAGhM+hwP1falCI=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento <code>AAAAAAGhM+T0hjwJ2Tc=</code></li>
 * </ul>
 */
public class RequerimientoBean {
    private int idRequerimiento;
    private Date fechaSolicitud;
    private int idInsumo;
    private int cantidadSolicitada;
    private String prioridad;
    private String estado;

    public RequerimientoBean() {
    }

    public int getIdRequerimiento() {
        return this.idRequerimiento;
    }

    public void setIdRequerimiento(int idRequerimiento) {
        this.idRequerimiento = idRequerimiento;
    }

    public Date getFechaSolicitud() {
        return this.fechaSolicitud;
    }

    public void setFechaSolicitud(Date fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public int getIdInsumo() {
        return this.idInsumo;
    }

    public void setIdInsumo(int idInsumo) {
        this.idInsumo = idInsumo;
    }

    public int getCantidadSolicitada() {
        return this.cantidadSolicitada;
    }

    public void setCantidadSolicitada(int cantidadSolicitada) {
        this.cantidadSolicitada = cantidadSolicitada;
    }

    public String getPrioridad() {
        return this.prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getEstado() {
        return this.estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public RequerimientoBean(int idRequerimiento, Date fechaSolicitud, int idInsumo, int cantidadSolicitada, String prioridad, String estado) {
        this.idRequerimiento = idRequerimiento;
        this.fechaSolicitud = fechaSolicitud;
        this.idInsumo = idInsumo;
        this.cantidadSolicitada = cantidadSolicitada;
        this.prioridad = prioridad;
        this.estado = estado;
    }
}
