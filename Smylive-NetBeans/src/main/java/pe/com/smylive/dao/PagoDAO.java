package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.PagoBean;

/**
 * PagoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DAO <code>AAAAAAGhM9/UTwRlS68=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_GenerarReporte <code>AAAAAAGhTUYsoXmC8qA=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * <li>Gestion de horarios / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTWJj6RkR8lY=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta <code>AAAAAAGhTWJC+Q492Og=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 */
public class PagoDAO {
    private Connection cn;

    public boolean registrarPago(PagoBean pago) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoDAO.registrarPago.");
    }

    public PagoBean buscarPagoPorId(int idPago) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoDAO.buscarPagoPorId.");
    }

    public List<PagoBean> listarPagosPorPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoDAO.listarPagosPorPaciente.");
    }

    public boolean actualizarEstadoPago(int idPago, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoDAO.actualizarEstadoPago.");
    }

    public List<PagoBean> listarPagosPorFechas(Date fechaInicio, Date fechaFin) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoDAO.listarPagosPorFechas.");
    }

    public List<PagoBean> listarPagosPorMetodo(String metodo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoDAO.listarPagosPorMetodo.");
    }
}
