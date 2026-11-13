package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.ReprogramacionBean;

/**
 * IReprogramacionService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / Interfaces <code>AAAAAAGhNAFr7sPOEp4=</code></li>
 * </ul>
 */
public interface IReprogramacionService {

    public List<CitaBean> previsualizarReprogramacion(int idHorarioOrigen);

    public List<pe.com.smylive.bean.horarios.HorarioBean> proponerHorariosAlternativos(int idCita);

    public boolean validarPlanReprogramacion(List<ReprogramacionBean> cambios);

    public boolean confirmarReprogramacionMasiva(List<ReprogramacionBean> cambios);

    public List<ReprogramacionBean> consultarResultado(String idLote);
}
