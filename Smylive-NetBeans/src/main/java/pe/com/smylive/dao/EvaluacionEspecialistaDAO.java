package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.EvaluacionEspecialistaBean;

/**
 * EvaluacionEspecialistaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DAO <code>AAAAAAGhMesTAsaka1k=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEvaluacion <code>AAAAAAGhNBZbR+1wqQI=</code></li>
 * </ul>
 */
public class EvaluacionEspecialistaDAO implements IEvaluacionEspecialistaDAO {
    private Connection cn;

    @Override
    public boolean registrarEvaluacion(EvaluacionEspecialistaBean evaluacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaDAO.registrarEvaluacion.");
    }

    @Override
    public boolean modificarEvaluacion(EvaluacionEspecialistaBean evaluacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaDAO.modificarEvaluacion.");
    }

    @Override
    public boolean actualizarEstadoEvaluacion(int idEvaluacion, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaDAO.actualizarEstadoEvaluacion.");
    }

    @Override
    public EvaluacionEspecialistaBean buscarEvaluacionPorDerivacion(int idDerivacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaDAO.buscarEvaluacionPorDerivacion.");
    }

    @Override
    public EvaluacionEspecialistaBean buscarEvaluacionPorId(int idEvaluacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaDAO.buscarEvaluacionPorId.");
    }

    @Override
    public List<EvaluacionEspecialistaBean> listarEvaluacionesPorPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaDAO.listarEvaluacionesPorPaciente.");
    }

    @Override
    public boolean vincularAHistoriaClinica(int idEvaluacion, int idHistoriaClinica) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaDAO.vincularAHistoriaClinica.");
    }
}
