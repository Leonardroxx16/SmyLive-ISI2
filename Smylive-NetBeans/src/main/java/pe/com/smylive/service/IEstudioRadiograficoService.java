package pe.com.smylive.service;

import java.util.ArrayList;
import pe.com.smylive.bean.EstudioRadiograficoBean;

/**
 * IEstudioRadiograficoService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhNBZjB/IO99w=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEstudioRadiografico <code>AAAAAAGhNcRzsXCLMYc=</code></li>
 * <li>Atencion de consultas externas / Interfaces <code>AAAAAAGhMerEC8IFsB8=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IEstudioRadiograficoDAO estudioDAO</code>.</p>
 */
public interface IEstudioRadiograficoService {

    public void adjuntarEstudioRadiografico(EstudioRadiograficoBean e);

    public ArrayList<EstudioRadiograficoBean> consultarEstudiosPorHistoria(int idHistoria);

    public EstudioRadiograficoBean consultarEstudio(int id);
}
