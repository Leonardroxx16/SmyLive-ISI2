package pe.com.smylive.bean;

import java.util.Date;

/**
 * OrdenCompraBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Beans <code>AAAAAAGhM+hwP1falCI=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago <code>AAAAAAGhTUtzBK/at9E=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * </ul>
 */
public class OrdenCompraBean {
    private int idOrdenCompra;
    private String codigo;
    private Date fechaEmision;
    private int idProveedor;
    private double total;
    private String estado;

    public OrdenCompraBean() {
    }

    public int getIdOrdenCompra() {
        return this.idOrdenCompra;
    }

    public void setIdOrdenCompra(int idOrdenCompra) {
        this.idOrdenCompra = idOrdenCompra;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Date getFechaEmision() {
        return this.fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public int getIdProveedor() {
        return this.idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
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

    public OrdenCompraBean(int idOrdenCompra, String codigo, Date fechaEmision, int idProveedor, double total, String estado) {
        this.idOrdenCompra = idOrdenCompra;
        this.codigo = codigo;
        this.fechaEmision = fechaEmision;
        this.idProveedor = idProveedor;
        this.total = total;
        this.estado = estado;
    }
}
