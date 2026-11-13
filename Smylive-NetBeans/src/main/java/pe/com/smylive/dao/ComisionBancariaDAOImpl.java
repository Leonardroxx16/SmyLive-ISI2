package pe.com.smylive.dao;

import java.util.List;
import pe.com.smylive.bean.ComisionBancaria;

/**
 * ComisionBancariaDAOImpl.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * </ul>
 */
public class ComisionBancariaDAOImpl implements IComisionBancariaDAO {

    @Override
    public ComisionBancaria buscarPorTipoTarjeta(String tipo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComisionBancariaDAOImpl.buscarPorTipoTarjeta.");
    }

    @Override
    public List<ComisionBancaria> listarVigentes() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComisionBancariaDAOImpl.listarVigentes.");
    }
}
