package pe.com.smylive.controller;

import pe.com.smylive.bean.ComisionBancaria;
import pe.com.smylive.bean.RecargoComision;
import pe.com.smylive.dao.ComisionBancariaDAOImpl;
import pe.com.smylive.dao.IComisionBancariaDAO;

/**
 * RecargoComisionController.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class RecargoComisionController {
    private IComisionBancariaDAO comisionDAO = new ComisionBancariaDAOImpl();

    public ComisionBancaria obtenerComision(String tipoTarjeta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoComisionController.obtenerComision.");
    }

    public RecargoComision calcularRecargo(double monto, String tipoTarjeta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoComisionController.calcularRecargo.");
    }

    public double calcularTotal(double monto, double recargo) {
        return monto + recargo;
    }

    public boolean validarMonto(double monto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoComisionController.validarMonto.");
    }
}
