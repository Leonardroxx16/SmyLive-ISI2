package pe.com.smylive.service;

import pe.com.smylive.bean.NotificacionBean;
import pe.com.smylive.bean.ReprogramacionBean;
import pe.com.smylive.dao.NotificacionDAO;
import pe.com.smylive.util.WhatsAppGateway;

/**
 * NotificacionServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Clases <code>AAAAAAGhNAFe778wFi0=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * </ul>
 */
public class NotificacionServiceImp implements INotificacionService {
    private NotificacionDAO notificacionDAO = new NotificacionDAO();
    private WhatsAppGateway canal;

    @Override
    public boolean notificarReprogramacion(ReprogramacionBean cambio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de NotificacionServiceImp.notificarReprogramacion.");
    }

    @Override
    public boolean enviarAviso(NotificacionBean aviso) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de NotificacionServiceImp.enviarAviso.");
    }

    @Override
    public int reintentarPendientes() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de NotificacionServiceImp.reintentarPendientes.");
    }
}
