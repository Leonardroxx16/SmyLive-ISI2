package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.SesionClinicaBean;

/**
 * SesionClinicaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / DAO <code>AAAAAAGhM+37pmqCEDM=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 */
public class SesionClinicaDAO {
    private Connection cn;

    public boolean registrarSesion(SesionClinicaBean s) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaDAO.registrarSesion.");
    }

    public boolean actualizarEstadoPieza(int idHistoria, String pieza, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaDAO.actualizarEstadoPieza.");
    }

    public List<SesionClinicaBean> listarSesionesPorHistoria(int idHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaDAO.listarSesionesPorHistoria.");
    }
}
