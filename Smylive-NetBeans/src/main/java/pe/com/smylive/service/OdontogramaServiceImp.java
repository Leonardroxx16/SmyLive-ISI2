package pe.com.smylive.service;

import pe.com.smylive.bean.OdontogramaBean;
import pe.com.smylive.dao.OdontogramaDAO;

/**
 * OdontogramaServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / Clases <code>AAAAAAGhM9xSZ9qWCbM=</code></li>
 * <li>Gestion plan de tratamiento / DC_ActualizarodontogramaEvolucion <code>AAAAAAGhTK+jB1k+p7M=</code></li>
 * <li>Gestion plan de tratamiento / DC_DiagnosticarOdontogramaInicial <code>AAAAAAGhTK+GvU5qrow=</code></li>
 * </ul>
 */
public class OdontogramaServiceImp implements IOdontogramaService {
    private OdontogramaDAO odontogramaDAO = new OdontogramaDAO();

    public OdontogramaServiceImp() {
    }

    @Override
    public boolean registrarOdontogramaInicial(OdontogramaBean odontograma) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaServiceImp.registrarOdontogramaInicial.");
    }

    @Override
    public OdontogramaBean consultarOdontogramaPorPlan(int idPlanTratamiento, String tipoOdontograma) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de OdontogramaServiceImp.consultarOdontogramaPorPlan.");
    }

    @Override
    public boolean actualizarOdontogramaEvolucion(OdontogramaBean odontograma) {
        return odontogramaDAO.actualizarOdontogramaEvolucion(odontograma);
    }
}
