package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.ProveedorBean;
import pe.com.smylive.dao.ProveedorDAO;

/**
 * ProveedorServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Clases <code>AAAAAAGhM+f5bUn+T3M=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarCatalogoProveedoresAutorizados <code>AAAAAAGhTUtiP6pwfwE=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * </ul>
 */
public class ProveedorServiceImp implements IProveedorService {
    private ProveedorDAO proveedorDAO = new ProveedorDAO();

    public List<ProveedorBean> listarProveedoresAutorizados() {
        return proveedorDAO.listarProveedoresAutorizados();
    }

    public boolean validarProveedor(int idProveedor) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProveedorServiceImp.validarProveedor.");
    }

    public ProveedorBean buscarProveedorPorRuc(String ruc) {
        return proveedorDAO.buscarProveedorPorRuc(ruc);
    }
}
