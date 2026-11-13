package pe.com.smylive.dao;

import java.util.List;
import pe.com.smylive.bean.EvaluacionEspecialistaBean;

/**
 * IEvaluacionEspecialistaDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de EvaluacionEspecialistaDAO.</p>
 */
public interface IEvaluacionEspecialistaDAO {

    public boolean registrarEvaluacion(EvaluacionEspecialistaBean evaluacion);

    public boolean modificarEvaluacion(EvaluacionEspecialistaBean evaluacion);

    public boolean actualizarEstadoEvaluacion(int idEvaluacion, String estado);

    public EvaluacionEspecialistaBean buscarEvaluacionPorDerivacion(int idDerivacion);

    public EvaluacionEspecialistaBean buscarEvaluacionPorId(int idEvaluacion);

    public List<EvaluacionEspecialistaBean> listarEvaluacionesPorPaciente(int idPaciente);

    public boolean vincularAHistoriaClinica(int idEvaluacion, int idHistoriaClinica);
}
