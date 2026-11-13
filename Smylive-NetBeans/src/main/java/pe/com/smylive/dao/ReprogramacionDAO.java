package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.ReprogramacionBean;

/**
 * ReprogramacionDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / DAO <code>AAAAAAGhNAF0ZshsFPo=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * </ul>
 */
public class ReprogramacionDAO {
    private Connection cn;

    public boolean registrar(ReprogramacionBean cambio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionDAO.registrar.");
    }

    public List<ReprogramacionBean> listarPorLote(String idLote) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionDAO.listarPorLote.");
    }
}
