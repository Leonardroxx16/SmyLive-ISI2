package pe.com.smylive.service;

import java.util.ArrayList;
import pe.com.smylive.bean.PacienteBean;

/**
 * IPacienteService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Interfaces <code>AAAAAAGhM9Q+p8M/+5M=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de cobranza / Interfaces <code>AAAAAAGhM9/47xbd/Oo=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IPacienteDAO pacienteDAO</code>.</p>
 */
public interface IPacienteService {

    public PacienteBean buscarPacientePorDni(String dni);

    public ArrayList<PacienteBean> buscarPacientesPorNombres(String nombres, String apellidos);

    public int registrarPacienteRapido(PacienteBean p);
}
