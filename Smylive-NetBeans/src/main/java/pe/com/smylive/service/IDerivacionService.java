package pe.com.smylive.service;

import java.util.ArrayList;
import pe.com.smylive.bean.DerivacionBean;

/**
 * IDerivacionService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DC_RegistrarDerivacion <code>AAAAAAGhNBZSFujStcw=</code></li>
 * <li>Atencion de consultas externas / Interfaces <code>AAAAAAGhMerEC8IFsB8=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IDerivacionDAO derivacionDAO</code>.</p>
 */
public interface IDerivacionService {

    public void derivarAEspecialista(DerivacionBean d);

    public ArrayList<DerivacionBean> consultarDerivacionesPaciente(int idPaciente);

    public DerivacionBean consultarDerivacion(int id);

    public void cambiarEstadoDerivacion(int id, String estado);
}
