package pe.com.smylive.service;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.EstadoCuentaBean;
import pe.com.smylive.bean.PagoBean;
import pe.com.smylive.dao.EstadoCuentaDAO;
import pe.com.smylive.dao.PagoDAO;

/**
 * PagoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Clases <code>AAAAAAGhM9/v/xI/Two=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_GenerarReporte <code>AAAAAAGhTUYsoXmC8qA=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta <code>AAAAAAGhTWJC+Q492Og=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * </ul>
 */
public class PagoServiceImp implements IPagoService {
    private PagoDAO pagoDAO = new PagoDAO();
    private EstadoCuentaDAO estadoCuentaDAO = new EstadoCuentaDAO();

    public boolean registrarTransaccion(PagoBean p) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServiceImp.registrarTransaccion.");
    }

    public boolean validarDatosPago(PagoBean p) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServiceImp.validarDatosPago.");
    }

    public List<PagoBean> generarReporteCobranza(Date fechaInicio, Date fechaFin) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServiceImp.generarReporteCobranza.");
    }

    public double calcularTotalCobrado(List<PagoBean> lista) {
        return lista.stream().mapToDouble(PagoBean::getMonto).sum();
    }

    public EstadoCuentaBean consultarEstadoCuenta(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServiceImp.consultarEstadoCuenta.");
    }

    public List<PagoBean> listarPagosPorPaciente(int idPaciente) {
        return pagoDAO.listarPagosPorPaciente(idPaciente);
    }

    public boolean registrarPagoEfectivo(PagoBean p) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServiceImp.registrarPagoEfectivo.");
    }

    public double calcularVuelto(double montoRecibido, double monto) {
        return montoRecibido - monto;
    }

    public boolean registrarPagoTarjeta(PagoBean p) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServiceImp.registrarPagoTarjeta.");
    }

    public boolean validarNroOperacion(String nroOperacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de PagoServiceImp.validarNroOperacion.");
    }
}
