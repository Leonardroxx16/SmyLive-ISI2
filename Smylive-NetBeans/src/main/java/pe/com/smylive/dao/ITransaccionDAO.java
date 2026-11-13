package pe.com.smylive.dao;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.Transaccion;

/**
 * ITransaccionDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 */
public interface ITransaccionDAO {

    public List<Transaccion> listarPorCuenta(int idCuenta);

    public boolean insertar(Transaccion t);

    public Transaccion buscarPorId(int id);

    public List<Transaccion> listarPorFechas(Date inicio, Date fin);
}
