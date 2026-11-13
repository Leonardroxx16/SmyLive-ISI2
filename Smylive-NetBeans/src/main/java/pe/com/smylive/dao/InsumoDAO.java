package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.InsumoBean;
import pe.com.smylive.bean.RequerimientoBean;
import pe.com.smylive.bean.TrasladoBean;

/**
 * InsumoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / DAO <code>AAAAAAGhM+hk/1M82I0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede <code>AAAAAAGhTUtSTqUGbgg=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento <code>AAAAAAGhM+T0hjwJ2Tc=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds <code>AAAAAAGhTUuWIbquq+o=</code></li>
 * </ul>
 */
public class InsumoDAO {
    private Connection cn;

    public InsumoBean buscarInsumoPorId(int idInsumo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoDAO.buscarInsumoPorId.");
    }

    public List<InsumoBean> listarInsumosPorSede(int idSede) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoDAO.listarInsumosPorSede.");
    }

    public boolean registrarRequerimiento(RequerimientoBean r) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoDAO.registrarRequerimiento.");
    }

    public boolean actualizarStock(int idInsumo, int cantidad) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoDAO.actualizarStock.");
    }

    public List<InsumoBean> listarInsumosStockCritico() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoDAO.listarInsumosStockCritico.");
    }

    public List<InsumoBean> listarInsumosStockCriticoPorSede(int idSede) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoDAO.listarInsumosStockCriticoPorSede.");
    }

    public boolean registrarTraslado(TrasladoBean t) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoDAO.registrarTraslado.");
    }
}
