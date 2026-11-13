package pe.com.smylive.dao;

import pe.com.smylive.bean.Pago;

/**
 * IPagoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * </ul>
 */
public interface IPagoDAO {

    public Pago buscarPorId(int idPago);

    public boolean insertar(Pago p);
}
