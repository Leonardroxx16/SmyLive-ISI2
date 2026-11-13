package pe.com.smylive.dao;

import pe.com.smylive.bean.OdontogramaBean;

/**
 * IOdontogramaDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de OdontogramaDAO.</p>
 */
public interface IOdontogramaDAO {

    public boolean registrarOdontograma(OdontogramaBean odontograma);

    public OdontogramaBean obtenerOdontogramaPorPlan(int idPlanTratamiento, String tipoOdontograma);

    public boolean actualizarOdontogramaEvolucion(OdontogramaBean odontograma);
}
