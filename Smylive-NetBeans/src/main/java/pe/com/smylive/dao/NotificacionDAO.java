package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.NotificacionBean;

/**
 * NotificacionDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / DAO <code>AAAAAAGhNAF0ZshsFPo=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * </ul>
 */
public class NotificacionDAO {
    private Connection cn;

    public boolean registrar(NotificacionBean aviso) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de NotificacionDAO.registrar.");
    }

    public boolean actualizarEstado(int idNotificacion, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de NotificacionDAO.actualizarEstado.");
    }

    public List<NotificacionBean> listarPendientes() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de NotificacionDAO.listarPendientes.");
    }
}
