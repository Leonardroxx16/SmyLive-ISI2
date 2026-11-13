package pe.com.smylive.service;

import pe.com.smylive.bean.OdontogramaBean;

/**
 * IOdontogramaService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion plan de tratamiento / DC_ActualizarodontogramaEvolucion <code>AAAAAAGhTK+jB1k+p7M=</code></li>
 * <li>Gestion plan de tratamiento / DC_DiagnosticarOdontogramaInicial <code>AAAAAAGhTK+GvU5qrow=</code></li>
 * <li>Gestion plan de tratamiento / Interfaces <code>AAAAAAGhM9xfV980bVs=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IOdontogramaDAO odontogramaDAO</code>.</p>
 */
public interface IOdontogramaService {

    public boolean registrarOdontogramaInicial(OdontogramaBean odontograma);

    public OdontogramaBean consultarOdontogramaPorPlan(int idPlanTratamiento, String tipoOdontograma);

    public boolean actualizarOdontogramaEvolucion(OdontogramaBean odontograma);
}
