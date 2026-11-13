package pe.com.smylive.service;

import pe.com.smylive.bean.EvaluacionEspecialistaBean;
import pe.com.smylive.dao.EvaluacionEspecialistaDAO;

/**
 * EvaluacionEspecialistaServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Clases <code>AAAAAAGhMeqMm71m/us=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEvaluacion <code>AAAAAAGhNBZbR+1wqQI=</code></li>
 * </ul>
 */
public class EvaluacionEspecialistaServiceImp {
    private EvaluacionEspecialistaDAO evaluacionDAO = new EvaluacionEspecialistaDAO();

    public void registrarEvaluacion(EvaluacionEspecialistaBean e) {
        if (!evaluacionDAO.registrarEvaluacion(e)) {
            throw new IllegalStateException("La operación fue rechazada.");
        }
    }

    public EvaluacionEspecialistaBean consultarEvaluacionPorDerivacion(int idDerivacion) {
        return evaluacionDAO.buscarEvaluacionPorDerivacion(idDerivacion);
    }
}
