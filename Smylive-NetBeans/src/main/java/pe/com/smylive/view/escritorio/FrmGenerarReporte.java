package pe.com.smylive.view.escritorio;

import com.toedter.calendar.JDateChooser;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JTable;
import pe.com.smylive.bean.Transaccion;

/**
 * FrmGenerarReporte.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista <code>AAAAAAGhM+EB3xuEeDc=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class FrmGenerarReporte {
    private JDateChooser dtpFechaInicio;
    private JDateChooser dtpFechaFin;
    private JComboBox cboTipoReporte;
    private JTable tblResultados;

    public void generarReporte() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmGenerarReporte.generarReporte.");
    }

    public void exportarReporte() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmGenerarReporte.exportarReporte.");
    }

    public void mostrarResultados(List<Transaccion> lista) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmGenerarReporte.mostrarResultados.");
    }

    public void mostrarMensaje(String mensaje) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmGenerarReporte.mostrarMensaje.");
    }
}
