package pe.com.smylive.dao;

import java.util.List;
import pe.com.smylive.bean.ComisionBancaria;

/**
 * IComisionBancariaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * </ul>
 */
public interface IComisionBancariaDAO {

    public ComisionBancaria buscarPorTipoTarjeta(String tipo);

    public List<ComisionBancaria> listarVigentes();
}
