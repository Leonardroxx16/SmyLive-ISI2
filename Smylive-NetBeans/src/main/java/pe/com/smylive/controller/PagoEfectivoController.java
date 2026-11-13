package pe.com.smylive.controller;

import pe.com.smylive.bean.CuentaPaciente;
import pe.com.smylive.bean.Pago;
import pe.com.smylive.dao.CuentaPacienteDAOImpl;
import pe.com.smylive.dao.ICuentaPacienteDAO;
import pe.com.smylive.dao.IPagoDAO;
import pe.com.smylive.dao.PagoDAOImpl;

/**
 * PagoEfectivoController.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class PagoEfectivoController {
    private IPagoDAO pagoDAO = new PagoDAOImpl();
    private ICuentaPacienteDAO cuentaDAO = new CuentaPacienteDAOImpl();

    public CuentaPaciente buscarCuentaPaciente(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoEfectivoController.buscarCuentaPaciente.");
    }

    public boolean registrarPagoEfectivo(Pago p) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoEfectivoController.registrarPagoEfectivo.");
    }

    public double calcularVuelto(double recibido, double monto) {
        return recibido - monto;
    }

    public boolean validarMonto(double monto, double saldo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoEfectivoController.validarMonto.");
    }

    public boolean actualizarSaldo(int idCuenta, double monto) {
        return cuentaDAO.actualizarSaldo(idCuenta, monto);
    }
}
