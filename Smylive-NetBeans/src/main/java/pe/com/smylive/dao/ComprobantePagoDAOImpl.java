package pe.com.smylive.dao;

import pe.com.smylive.bean.ComprobantePago;

/**
 * ComprobantePagoDAOImpl.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * </ul>
 */
public class ComprobantePagoDAOImpl implements IComprobantePagoDAO {

    @Override
    public boolean insertar(ComprobantePago c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobantePagoDAOImpl.insertar.");
    }

    @Override
    public ComprobantePago buscarPorPago(int idPago) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobantePagoDAOImpl.buscarPorPago.");
    }

    @Override
    public int obtenerUltimoCorrelativo(String serie) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobantePagoDAOImpl.obtenerUltimoCorrelativo.");
    }
}
