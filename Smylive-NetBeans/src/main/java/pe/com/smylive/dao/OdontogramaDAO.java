package pe.com.smylive.dao;

import java.sql.Connection;
import pe.com.smylive.bean.OdontogramaBean;

/**
 * OdontogramaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DAO <code>AAAAAAGhM9ylL+PUoaU=</code></li>
 * <li>Gestion plan de tratamiento / DC_ActualizarodontogramaEvolucion <code>AAAAAAGhTK+jB1k+p7M=</code></li>
 * <li>Gestion plan de tratamiento / DC_DiagnosticarOdontogramaInicial <code>AAAAAAGhTK+GvU5qrow=</code></li>
 * </ul>
 */
public class OdontogramaDAO implements IOdontogramaDAO {
    private Connection cn;

    public OdontogramaDAO() {
    }

    @Override
    public boolean registrarOdontograma(OdontogramaBean odontograma) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaDAO.registrarOdontograma.");
    }

    @Override
    public OdontogramaBean obtenerOdontogramaPorPlan(int idPlanTratamiento, String tipoOdontograma) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaDAO.obtenerOdontogramaPorPlan.");
    }

    @Override
    public boolean actualizarOdontogramaEvolucion(OdontogramaBean odontograma) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaDAO.actualizarOdontogramaEvolucion.");
    }
}
