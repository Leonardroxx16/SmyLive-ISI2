package pe.com.smylive.dao;

import java.sql.Connection;
import pe.com.smylive.bean.ComprobanteBean;

/**
 * ComprobanteDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTWJj6RkR8lY=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta <code>AAAAAAGhTWJC+Q492Og=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 */
public class ComprobanteDAO {
    private Connection cn;

    public boolean registrarComprobante(ComprobanteBean c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteDAO.registrarComprobante.");
    }

    public ComprobanteBean buscarComprobantePorPago(int idPago) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteDAO.buscarComprobantePorPago.");
    }

    public int obtenerUltimoCorrelativo(String serie) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ComprobanteDAO.obtenerUltimoCorrelativo.");
    }
}
