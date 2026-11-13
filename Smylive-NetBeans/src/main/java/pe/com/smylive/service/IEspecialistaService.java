package pe.com.smylive.service;

import java.util.ArrayList;
import pe.com.smylive.bean.EspecialistaBean;

/**
 * IEspecialistaService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DC_ConsultarEspecialistas <code>AAAAAAGhMehOE4qv07s=</code></li>
 * <li>Atencion de consultas externas / Interfaces <code>AAAAAAGhMerEC8IFsB8=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IEspecialistaDAO especialistaDAO</code>.</p>
 */
public interface IEspecialistaService {

    public ArrayList<EspecialistaBean> consultarEspecialistasAutorizados();

    public ArrayList<EspecialistaBean> filtrarPorEspecialidad(String especialidad);

    public EspecialistaBean obtenerEspecialistaPorId(int id);
}
