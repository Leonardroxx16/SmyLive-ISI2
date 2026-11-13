package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.ReprogramacionBean;
import pe.com.smylive.dao.ReprogramacionDAO;
import pe.com.smylive.util.ConexionBD;

/**
 * ReprogramacionServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / Clases <code>AAAAAAGhNAFe778wFi0=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * </ul>
 */
public class ReprogramacionServiceImp implements IReprogramacionService {
    private IHorarioService horarioService;
    private ICitaService citaService;
    private INotificacionService notificacionService;
    private ReprogramacionDAO reprogramacionDAO = new ReprogramacionDAO();
    private ConexionBD conexion;

    @Override
    public List<CitaBean> previsualizarReprogramacion(int idHorarioOrigen) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionServiceImp.previsualizarReprogramacion.");
    }

    @Override
    public List<pe.com.smylive.bean.horarios.HorarioBean> proponerHorariosAlternativos(int idCita) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionServiceImp.proponerHorariosAlternativos.");
    }

    @Override
    public boolean validarPlanReprogramacion(List<ReprogramacionBean> cambios) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionServiceImp.validarPlanReprogramacion.");
    }

    @Override
    public boolean confirmarReprogramacionMasiva(List<ReprogramacionBean> cambios) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionServiceImp.confirmarReprogramacionMasiva.");
    }

    @Override
    public List<ReprogramacionBean> consultarResultado(String idLote) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReprogramacionServiceImp.consultarResultado.");
    }
}
