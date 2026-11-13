package pe.com.smylive.view.escritorio;

import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import pe.com.smylive.bean.CuentaPaciente;

/**
 * FrmConsultarEstadoCuenta.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista <code>AAAAAAGhM+EB3xuEeDc=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / Vista. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class FrmConsultarEstadoCuenta {
    private JTextField txtDniPaciente;
    private JLabel lblSaldoPendiente;
    private JLabel lblTotalPagado;
    private JTable tblMovimientos;

    public void buscarPaciente() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmConsultarEstadoCuenta.buscarPaciente.");
    }

    public void consultarEstadoCuenta() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmConsultarEstadoCuenta.consultarEstadoCuenta.");
    }

    public void mostrarEstadoCuenta(CuentaPaciente c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmConsultarEstadoCuenta.mostrarEstadoCuenta.");
    }

    public void mostrarMensaje(String mensaje) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmConsultarEstadoCuenta.mostrarMensaje.");
    }
}
