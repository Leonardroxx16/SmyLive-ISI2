package pe.com.smylive.service;

import java.util.ArrayList;
import pe.com.smylive.bean.EstudioRadiograficoBean;
import pe.com.smylive.dao.EstudioRadiograficoDAO;

/**
 * EstudioRadiograficoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Clases <code>AAAAAAGhMeqMm71m/us=</code></li>
 * <li>Atencion de consultas externas / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhNBZjB/IO99w=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEstudioRadiografico <code>AAAAAAGhNcRzsXCLMYc=</code></li>
 * </ul>
 */
public class EstudioRadiograficoServiceImp {
    private EstudioRadiograficoDAO estudioDAO = new EstudioRadiograficoDAO();

    public void adjuntarEstudioRadiografico(EstudioRadiograficoBean e) {
        if (!estudioDAO.registrarEstudio(e)) {
            throw new IllegalStateException("La operación fue rechazada.");
        }
    }

    public ArrayList<EstudioRadiograficoBean> consultarEstudiosPorHistoria(int idHistoria) {
        return new ArrayList<>(estudioDAO.listarEstudiosPorHistoria(idHistoria));
    }

    public EstudioRadiograficoBean consultarEstudio(int id) {
        return estudioDAO.buscarEstudioPorId(id);
    }
}
