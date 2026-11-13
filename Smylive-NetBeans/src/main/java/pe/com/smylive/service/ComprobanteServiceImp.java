package pe.com.smylive.service;

import pe.com.smylive.bean.ComprobanteBean;
import pe.com.smylive.dao.ComprobanteDAO;
import pe.com.smylive.dao.PagoDAO;

/**
 * ComprobanteServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Clases <code>AAAAAAGhM9/v/xI/Two=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTWJj6RkR8lY=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta <code>AAAAAAGhTWJC+Q492Og=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 */
public class ComprobanteServiceImp implements IComprobanteService {
    private ComprobanteDAO comprobanteDAO = new ComprobanteDAO();
    private PagoDAO pagoDAO = new PagoDAO();

    public ComprobanteBean generarComprobante(int idPago) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteServiceImp.generarComprobante.");
    }

    public ComprobanteBean emitirComprobante(int idPago, String tipo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteServiceImp.emitirComprobante.");
    }

    public String generarNumeroSerie(String tipo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteServiceImp.generarNumeroSerie.");
    }

    public double calcularIGV(double monto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteServiceImp.calcularIGV.");
    }
}
