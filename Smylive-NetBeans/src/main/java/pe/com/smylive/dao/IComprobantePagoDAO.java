package pe.com.smylive.dao;

import pe.com.smylive.bean.ComprobantePago;

/**
 * IComprobantePagoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * </ul>
 */
public interface IComprobantePagoDAO {

    public boolean insertar(ComprobantePago c);

    public ComprobantePago buscarPorPago(int idPago);

    public int obtenerUltimoCorrelativo(String serie);
}
