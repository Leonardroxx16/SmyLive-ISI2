package pe.com.smylive.controller;

import pe.com.smylive.bean.CuentaPaciente;
import pe.com.smylive.bean.PagoTarjeta;
import pe.com.smylive.dao.ComisionBancariaDAOImpl;
import pe.com.smylive.dao.CuentaPacienteDAOImpl;
import pe.com.smylive.dao.IComisionBancariaDAO;
import pe.com.smylive.dao.ICuentaPacienteDAO;
import pe.com.smylive.dao.IPagoDAO;
import pe.com.smylive.dao.PagoDAOImpl;

/**
 * PagoTarjetaController.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class PagoTarjetaController {
    private IPagoDAO pagoDAO = new PagoDAOImpl();
    private ICuentaPacienteDAO cuentaDAO = new CuentaPacienteDAOImpl();
    private IComisionBancariaDAO comisionDAO = new ComisionBancariaDAOImpl();

    public CuentaPaciente buscarCuentaPaciente(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoTarjetaController.buscarCuentaPaciente.");
    }

    public double calcularRecargo(double monto, String tipoTarjeta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoTarjetaController.calcularRecargo.");
    }

    public boolean registrarPagoTarjeta(PagoTarjeta p) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoTarjetaController.registrarPagoTarjeta.");
    }

    public boolean validarNroOperacion(String nro) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoTarjetaController.validarNroOperacion.");
    }

    public boolean actualizarSaldo(int idCuenta, double monto) {
        return cuentaDAO.actualizarSaldo(idCuenta, monto);
    }
}
