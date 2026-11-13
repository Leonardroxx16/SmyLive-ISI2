package pe.com.smylive.dao;

import java.sql.Connection;
import pe.com.smylive.bean.ComprobantePagoBean;
import pe.com.smylive.bean.OrdenCompraBean;

/**
 * OrdenCompraDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / DAO <code>AAAAAAGhM+hk/1M82I0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago <code>AAAAAAGhTUtzBK/at9E=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * </ul>
 */
public class OrdenCompraDAO {
    private Connection cn;

    public OrdenCompraBean buscarOrdenCompraPorId(int idOrden) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraDAO.buscarOrdenCompraPorId.");
    }

    public boolean actualizarEstadoOrden(int idOrden, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraDAO.actualizarEstadoOrden.");
    }

    public boolean registrarOrdenCompra(OrdenCompraBean o) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraDAO.registrarOrdenCompra.");
    }

    public boolean registrarComprobantePago(ComprobantePagoBean c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraDAO.registrarComprobantePago.");
    }
}
