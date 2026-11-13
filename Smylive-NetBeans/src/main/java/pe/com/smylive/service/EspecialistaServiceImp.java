package pe.com.smylive.service;

import java.util.ArrayList;
import pe.com.smylive.bean.EspecialistaBean;
import pe.com.smylive.dao.EspecialistaDAO;
import pe.com.smylive.dao.IEspecialistaDAO;

/**
 * EspecialistaServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Clases <code>AAAAAAGhMeqMm71m/us=</code></li>
 * <li>Atencion de consultas externas / DC_ConsultarEspecialistas <code>AAAAAAGhMehOE4qv07s=</code></li>
 * </ul>
 */
public class EspecialistaServiceImp {
    private IEspecialistaDAO especialistaDAO = new EspecialistaDAO();

    public ArrayList<EspecialistaBean> consultarEspecialistasAutorizados() {
        return new ArrayList<>(especialistaDAO.listarEspecialistasAutorizados());
    }

    public ArrayList<EspecialistaBean> filtrarPorEspecialidad(String especialidad) {
        return new ArrayList<>(especialistaDAO.buscarPorEspecialidad(especialidad));
    }

    public EspecialistaBean obtenerEspecialistaPorId(int id) {
        return especialistaDAO.buscarPorId(id);
    }
}
