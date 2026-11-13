package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.PacienteBean;
import pe.com.smylive.dao.IPacienteDAO;
import pe.com.smylive.dao.PacienteDAO;

/**
 * PacienteServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Clases <code>AAAAAAGhM9Qw4L6h/S8=</code></li>
 * <li>Gestion de cobranza / Clases <code>AAAAAAGhM9/v/xI/Two=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 * <p>Realizaciones UML con retornos incompatibles: pe.com.smylive.service.IPacienteService.</p>
 */
public class PacienteServiceImp {
    private IPacienteDAO pacienteDAO = new PacienteDAO();

    public PacienteServiceImp() {
    }

    public PacienteBean buscarPacientePorDni(String dni) {
        return pacienteDAO.buscarPorDni(dni);
    }

    public List<PacienteBean> buscarPacientesPorNombres(String nombres, String apellidos) {
        return pacienteDAO.buscarPorNombres(nombres, apellidos);
    }

    public int registrarPacienteRapido(PacienteBean p) {
        return pacienteDAO.registrarPacienteRapido(p);
    }

    public PacienteBean validarPaciente(String dni) {
        return pacienteDAO.buscarPacientePorDni(dni);
    }
}
