package pe.com.smylive.view.escritorio;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import pe.com.smylive.bean.ComprobantePago;

/**
 * FrmEmitirComprobante.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista <code>AAAAAAGhM+EB3xuEeDc=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class FrmEmitirComprobante {
    private JComboBox cboTipoComprobante;
    private JTextField txtRucDni;
    private JTable tblDetalle;
    private JLabel lblTotal;

    public void cargarPago(int idPago) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmEmitirComprobante.cargarPago.");
    }

    public void emitirComprobante() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmEmitirComprobante.emitirComprobante.");
    }

    public void mostrarComprobante(ComprobantePago c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmEmitirComprobante.mostrarComprobante.");
    }

    public void mostrarMensaje(String mensaje) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmEmitirComprobante.mostrarMensaje.");
    }
}
