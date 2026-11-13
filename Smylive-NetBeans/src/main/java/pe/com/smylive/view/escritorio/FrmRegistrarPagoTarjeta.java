package pe.com.smylive.view.escritorio;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 * FrmRegistrarPagoTarjeta.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista <code>AAAAAAGhM+EB3xuEeDc=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class FrmRegistrarPagoTarjeta {
    private JTextField txtDniPaciente;
    private JLabel lblSaldoPendiente;
    private JComboBox cboTipoTarjeta;
    private JTextField txtNroOperacion;
    private JLabel lblRecargo;
    private JLabel lblTotalCobrar;

    public void buscarPaciente() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarPagoTarjeta.buscarPaciente.");
    }

    public void calcularTotal() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarPagoTarjeta.calcularTotal.");
    }

    public void registrarPago() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarPagoTarjeta.registrarPago.");
    }

    public void mostrarMensaje(String mensaje) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarPagoTarjeta.mostrarMensaje.");
    }
}
