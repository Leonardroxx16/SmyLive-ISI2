package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.ArrayList;
import pe.com.smylive.bean.PacienteBean;

/**
 * PacienteDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / DAO <code>AAAAAAGhM9SvEMffFDs=</code></li>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 */
public class PacienteDAO implements IPacienteDAO {
    private Connection cn;

    public PacienteDAO() {
    }

    @Override
    public PacienteBean buscarPorDni(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteDAO.buscarPorDni.");
    }

    @Override
    public ArrayList<PacienteBean> buscarPorNombres(String nombres, String apellidos) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteDAO.buscarPorNombres.");
    }

    @Override
    public int registrarPacienteRapido(PacienteBean paciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteDAO.registrarPacienteRapido.");
    }

    @Override
    public PacienteBean buscarPacientePorDni(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteDAO.buscarPacientePorDni.");
    }

    @Override
    public PacienteBean buscarPacientePorId(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PacienteDAO.buscarPacientePorId.");
    }
}
