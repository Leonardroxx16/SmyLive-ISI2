package pe.com.smylive.dao;

import java.sql.Connection;
import pe.com.smylive.bean.DevolucionBean;
import pe.com.smylive.bean.RecepcionBean;

/**
 * RecepcionDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / DAO <code>AAAAAAGhM+hk/1M82I0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * </ul>
 */
public class RecepcionDAO {
    private Connection cn;

    public boolean registrarRecepcion(RecepcionBean r) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecepcionDAO.registrarRecepcion.");
    }

    public RecepcionBean buscarRecepcionPorOrden(int idOrden) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecepcionDAO.buscarRecepcionPorOrden.");
    }

    public RecepcionBean buscarRecepcionPorId(int idRecepcion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecepcionDAO.buscarRecepcionPorId.");
    }

    public boolean registrarDevolucion(DevolucionBean d) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecepcionDAO.registrarDevolucion.");
    }
}
