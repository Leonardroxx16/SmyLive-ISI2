package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.ProveedorBean;

/**
 * ProveedorDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / DAO <code>AAAAAAGhM+hk/1M82I0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarCatalogoProveedoresAutorizados <code>AAAAAAGhTUtiP6pwfwE=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * </ul>
 */
public class ProveedorDAO {
    private Connection cn;

    public List<ProveedorBean> listarProveedoresAutorizados() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProveedorDAO.listarProveedoresAutorizados.");
    }

    public ProveedorBean buscarProveedorPorId(int idProveedor) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProveedorDAO.buscarProveedorPorId.");
    }

    public ProveedorBean buscarProveedorPorRuc(String ruc) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProveedorDAO.buscarProveedorPorRuc.");
    }
}
