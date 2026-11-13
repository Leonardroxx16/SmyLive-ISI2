package pe.com.smylive.service;

import java.util.ArrayList;
import pe.com.smylive.bean.DerivacionBean;
import pe.com.smylive.dao.DerivacionDAO;

/**
 * DerivacionServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Clases <code>AAAAAAGhMeqMm71m/us=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarDerivacion <code>AAAAAAGhNBZSFujStcw=</code></li>
 * </ul>
 */
public class DerivacionServiceImp {
    private DerivacionDAO derivacionDAO = new DerivacionDAO();

    public void derivarAEspecialista(DerivacionBean d) {
        if (!derivacionDAO.registrarDerivacion(d)) {
            throw new IllegalStateException("La operación fue rechazada.");
        }
    }

    public ArrayList<DerivacionBean> consultarDerivacionesPaciente(int idPaciente) {
        return new ArrayList<>(derivacionDAO.listarDerivacionesPorPaciente(idPaciente));
    }

    public DerivacionBean consultarDerivacion(int id) {
        return derivacionDAO.buscarDerivacionPorId(id);
    }

    public void cambiarEstadoDerivacion(int id, String estado) {
        if (!derivacionDAO.actualizarEstadoDerivacion(id, estado)) {
            throw new IllegalStateException("La operación fue rechazada.");
        }
    }
}
