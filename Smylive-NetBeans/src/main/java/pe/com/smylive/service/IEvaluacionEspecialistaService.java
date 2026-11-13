package pe.com.smylive.service;

import pe.com.smylive.bean.EvaluacionEspecialistaBean;

/**
 * IEvaluacionEspecialistaService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DC_RegistrarEvaluacion <code>AAAAAAGhNBZbR+1wqQI=</code></li>
 * <li>Atencion de consultas externas / Interfaces <code>AAAAAAGhMerEC8IFsB8=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IEvaluacionEspecialistaDAO evaluacionDAO</code>.</p>
 */
public interface IEvaluacionEspecialistaService {

    public void registrarEvaluacion(EvaluacionEspecialistaBean e);

    public EvaluacionEspecialistaBean consultarEvaluacionPorDerivacion(int idDerivacion);
}
