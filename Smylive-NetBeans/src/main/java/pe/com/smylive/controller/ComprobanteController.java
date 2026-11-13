package pe.com.smylive.controller;

import pe.com.smylive.bean.ComprobantePago;
import pe.com.smylive.bean.Pago;
import pe.com.smylive.dao.ComprobantePagoDAOImpl;
import pe.com.smylive.dao.IComprobantePagoDAO;
import pe.com.smylive.dao.IPagoDAO;
import pe.com.smylive.dao.PagoDAOImpl;

/**
 * ComprobanteController.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class ComprobanteController {
    private IComprobantePagoDAO comprobanteDAO = new ComprobantePagoDAOImpl();
    private IPagoDAO pagoDAO = new PagoDAOImpl();

    public Pago obtenerPago(int idPago) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteController.obtenerPago.");
    }

    public ComprobantePago emitirComprobante(int idPago, String tipo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteController.emitirComprobante.");
    }

    public String generarNumeroSerie(String tipo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteController.generarNumeroSerie.");
    }

    public boolean enviarComprobante(ComprobantePago c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteController.enviarComprobante.");
    }
}
