package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.RecargoBean;

/**
 * RecargoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS <code>AAAAAAGhTUZssYntdoU=</code></li>
 * <li>Gestion de horarios / DC_CalcularRecargoComisionBancaria <code>AAAAAAGhTWJ2eh57u8I=</code></li>
 * </ul>
 */
public class RecargoDAO {
    private Connection cn;

    public RecargoBean buscarRecargoPorTipoTarjeta(String tipoTarjeta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoDAO.buscarRecargoPorTipoTarjeta.");
    }

    public List<RecargoBean> listarRecargosVigentes() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoDAO.listarRecargosVigentes.");
    }
}
