package pe.com.smylive.controller;

import java.util.List;
import pe.com.smylive.bean.CuentaPaciente;
import pe.com.smylive.bean.Transaccion;
import pe.com.smylive.dao.CuentaPacienteDAOImpl;
import pe.com.smylive.dao.ICuentaPacienteDAO;
import pe.com.smylive.dao.ITransaccionDAO;
import pe.com.smylive.dao.TransaccionDAOImpl;

/**
 * EstadoCuentaController.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class EstadoCuentaController {
    private ICuentaPacienteDAO cuentaDAO = new CuentaPacienteDAOImpl();
    private ITransaccionDAO transaccionDAO = new TransaccionDAOImpl();

    public CuentaPaciente buscarCuentaPorDni(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstadoCuentaController.buscarCuentaPorDni.");
    }

    public List<Transaccion> listarMovimientos(int idCuenta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstadoCuentaController.listarMovimientos.");
    }

    public double calcularSaldoPendiente(int idCuenta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstadoCuentaController.calcularSaldoPendiente.");
    }

    public boolean validarDni(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstadoCuentaController.validarDni.");
    }
}
