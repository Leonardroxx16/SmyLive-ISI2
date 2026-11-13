package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.InsumoBean;
import pe.com.smylive.bean.RequerimientoBean;
import pe.com.smylive.bean.TrasladoBean;
import pe.com.smylive.dao.InsumoDAO;

/**
 * InsumoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Clases <code>AAAAAAGhM+f5bUn+T3M=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede <code>AAAAAAGhTUtSTqUGbgg=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento <code>AAAAAAGhM+T0hjwJ2Tc=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds <code>AAAAAAGhTUuWIbquq+o=</code></li>
 * </ul>
 */
public class InsumoServiceImp implements IInsumoService {
    private InsumoDAO insumoDAO;

    public boolean registrarRequerimiento(RequerimientoBean r) {
        return insumoDAO.registrarRequerimiento(r);
    }

    public InsumoBean consultarStockInsumo(int idInsumo) {
        return insumoDAO.buscarInsumoPorId(idInsumo);
    }

    public boolean validarCantidadSolicitada(int cantidad) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoServiceImp.validarCantidadSolicitada.");
    }

    public boolean actualizarStock(int idInsumo, int cantidad) {
        return insumoDAO.actualizarStock(idInsumo, cantidad);
    }

    public List<InsumoBean> listarInsumosStockCritico() {
        return insumoDAO.listarInsumosStockCritico();
    }

    public List<InsumoBean> consultarReporteStockCritico(int idSede) {
        return insumoDAO.listarInsumosStockCriticoPorSede(idSede);
    }

    public boolean validarSede(int idSede) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoServiceImp.validarSede.");
    }

    public boolean descontarStock(int idInsumo, int cantidad) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoServiceImp.descontarStock.");
    }

    public boolean registrarTraslado(TrasladoBean t) {
        return insumoDAO.registrarTraslado(t);
    }

    public boolean validarStockDisponible(int idInsumo, int idSede, int cantidad) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoServiceImp.validarStockDisponible.");
    }

    public boolean asignarInsumoASede(int idInsumo, int idSede, int cantidad) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de InsumoServiceImp.asignarInsumoASede.");
    }
}
