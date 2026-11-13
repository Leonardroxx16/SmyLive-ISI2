package pe.com.smylive.controller;

import pe.com.smylive.bean.CuentaPaciente;
import pe.com.smylive.bean.Transaccion;
import pe.com.smylive.dao.CuentaPacienteDAOImpl;
import pe.com.smylive.dao.ICuentaPacienteDAO;
import pe.com.smylive.dao.ITransaccionDAO;
import pe.com.smylive.dao.TransaccionDAOImpl;

/**
 * TransaccionController.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn. AS Asistente Dental (vía FrmRegistrarTransaccion); AS Paciente (vía FrmRegistrarTransaccion); AS Recepcionista (vía FrmRegistrarTransaccion).</li>
 * </ul>
 */
public class TransaccionController {
    private ITransaccionDAO transaccionDAO = new TransaccionDAOImpl();
    private ICuentaPacienteDAO cuentaDAO = new CuentaPacienteDAOImpl();

    public CuentaPaciente buscarCuentaPaciente(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de TransaccionController.buscarCuentaPaciente.");
    }

    public boolean registrarTransaccion(Transaccion t) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de TransaccionController.registrarTransaccion.");
    }

    public boolean validarMonto(double monto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de TransaccionController.validarMonto.");
    }

    public boolean actualizarSaldo(int idCuenta, double monto) {
        return cuentaDAO.actualizarSaldo(idCuenta, monto);
    }
}
