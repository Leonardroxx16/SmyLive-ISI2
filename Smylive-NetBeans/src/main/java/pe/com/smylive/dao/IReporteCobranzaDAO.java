package pe.com.smylive.dao;

import java.util.Date;
import pe.com.smylive.bean.ReporteCobranza;

/**
 * IReporteCobranzaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * </ul>
 */
public interface IReporteCobranzaDAO {

    public boolean registrarReporte(ReporteCobranza r);

    public ReporteCobranza obtenerResumen(Date inicio, Date fin);
}
