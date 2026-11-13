package pe.com.smylive.dao;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.Transaccion;

/**
 * TransaccionDAOImpl.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 */
public class TransaccionDAOImpl implements ITransaccionDAO {

    @Override
    public List<Transaccion> listarPorFechas(Date inicio, Date fin) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de TransaccionDAOImpl.listarPorFechas.");
    }

    @Override
    public List<Transaccion> listarPorCuenta(int idCuenta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de TransaccionDAOImpl.listarPorCuenta.");
    }

    @Override
    public boolean insertar(Transaccion t) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de TransaccionDAOImpl.insertar.");
    }

    @Override
    public Transaccion buscarPorId(int id) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de TransaccionDAOImpl.buscarPorId.");
    }
}
