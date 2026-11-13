package pe.com.smylive.dao;

import java.util.Date;
import pe.com.smylive.bean.ReporteCobranza;

/**
 * ReporteCobranzaDAOImpl.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * </ul>
 */
public class ReporteCobranzaDAOImpl implements IReporteCobranzaDAO {

    @Override
    public boolean registrarReporte(ReporteCobranza r) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReporteCobranzaDAOImpl.registrarReporte.");
    }

    @Override
    public ReporteCobranza obtenerResumen(Date inicio, Date fin) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReporteCobranzaDAOImpl.obtenerResumen.");
    }
}
