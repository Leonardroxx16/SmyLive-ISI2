package pe.com.smylive.service;

import pe.com.smylive.bean.NotificacionBean;
import pe.com.smylive.bean.ReprogramacionBean;

/**
 * INotificacionService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / Interfaces <code>AAAAAAGhNAFr7sPOEp4=</code></li>
 * </ul>
 */
public interface INotificacionService {

    public boolean notificarReprogramacion(ReprogramacionBean cambio);

    public boolean enviarAviso(NotificacionBean aviso);

    public int reintentarPendientes();
}
