package pe.com.smylive.view.escritorio;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;
import pe.com.smylive.bean.RecargoComision;

/**
 * FrmCalcularRecargoPOS.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista <code>AAAAAAGhM+EB3xuEeDc=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class FrmCalcularRecargoPOS {
    private JTextField txtMontoBase;
    private JComboBox cboTipoTarjeta;
    private JLabel lblComision;
    private JLabel lblTotalConRecargo;

    public void calcularRecargo() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmCalcularRecargoPOS.calcularRecargo.");
    }

    public void mostrarResultado(RecargoComision r) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmCalcularRecargoPOS.mostrarResultado.");
    }

    public void mostrarMensaje(String mensaje) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmCalcularRecargoPOS.mostrarMensaje.");
    }
}
