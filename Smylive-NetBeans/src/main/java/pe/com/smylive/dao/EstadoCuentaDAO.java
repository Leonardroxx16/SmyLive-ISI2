package pe.com.smylive.dao;

import java.sql.Connection;
import pe.com.smylive.bean.EstadoCuentaBean;

/**
 * EstadoCuentaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * </ul>
 */
public class EstadoCuentaDAO {
    private Connection cn;

    public EstadoCuentaBean buscarPorPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstadoCuentaDAO.buscarPorPaciente.");
    }

    public double obtenerSaldoPendiente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstadoCuentaDAO.obtenerSaldoPendiente.");
    }
}
