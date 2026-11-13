package pe.com.smylive.controller;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.ReporteCobranza;
import pe.com.smylive.bean.Transaccion;
import pe.com.smylive.dao.IReporteCobranzaDAO;
import pe.com.smylive.dao.ITransaccionDAO;
import pe.com.smylive.dao.ReporteCobranzaDAOImpl;
import pe.com.smylive.dao.TransaccionDAOImpl;

/**
 * ReporteCobranzaController.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores <code>AAAAAAGhM+EJNyAixtY=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class ReporteCobranzaController {
    private ITransaccionDAO transaccionDAO = new TransaccionDAOImpl();
    private IReporteCobranzaDAO reporteDAO = new ReporteCobranzaDAOImpl();

    public ReporteCobranza generarReporte(Date inicio, Date fin, String tipo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReporteCobranzaController.generarReporte.");
    }

    public boolean validarRangoFechas(Date inicio, Date fin) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReporteCobranzaController.validarRangoFechas.");
    }

    public double calcularTotales(List<Transaccion> lista) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReporteCobranzaController.calcularTotales.");
    }

    public boolean exportarReporte(ReporteCobranza reporte, String formato) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReporteCobranzaController.exportarReporte.");
    }
}
