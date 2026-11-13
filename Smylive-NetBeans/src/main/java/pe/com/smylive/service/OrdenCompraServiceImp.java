package pe.com.smylive.service;

import pe.com.smylive.bean.ComprobantePagoBean;
import pe.com.smylive.bean.OrdenCompraBean;
import pe.com.smylive.dao.OrdenCompraDAO;

/**
 * OrdenCompraServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Clases <code>AAAAAAGhM+f5bUn+T3M=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago <code>AAAAAAGhTUtzBK/at9E=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * </ul>
 */
public class OrdenCompraServiceImp implements IOrdenCompraService {
    private OrdenCompraDAO ordenCompraDAO = new OrdenCompraDAO();

    public OrdenCompraBean buscarOrdenCompra(int idOrden) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraServiceImp.buscarOrdenCompra.");
    }

    public boolean actualizarEstadoOrden(int idOrden, String estado) {
        return ordenCompraDAO.actualizarEstadoOrden(idOrden, estado);
    }

    public boolean generarOrdenCompra(OrdenCompraBean o) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraServiceImp.generarOrdenCompra.");
    }

    public double calcularTotalOrden(OrdenCompraBean o) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraServiceImp.calcularTotalOrden.");
    }

    public boolean registrarComprobantePago(ComprobantePagoBean c) {
        return ordenCompraDAO.registrarComprobantePago(c);
    }

    public boolean validarMontoComprobante(int idOrden, double monto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OrdenCompraServiceImp.validarMontoComprobante.");
    }
}
