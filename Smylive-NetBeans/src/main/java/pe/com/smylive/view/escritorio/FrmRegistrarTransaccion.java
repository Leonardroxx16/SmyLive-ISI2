package pe.com.smylive.view.escritorio;

import javax.swing.JComboBox;
import javax.swing.JTextField;

/**
 * FrmRegistrarTransaccion.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * <li>Gestion de cobranza / Vista <code>AAAAAAGhM+EB3xuEeDc=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn. AS Asistente Dental (directa); AS Paciente (directa); AS Recepcionista (directa).</li>
 * <li>Gestion de cobranza / Vista. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class FrmRegistrarTransaccion {
    private JTextField txtDniPaciente;
    private JComboBox cboTipoTransaccion;
    private JTextField txtMonto;
    private JComboBox cboMetodoPago;

    public void buscarPaciente() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarTransaccion.buscarPaciente.");
    }

    public void registrarTransaccion() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarTransaccion.registrarTransaccion.");
    }

    public void mostrarMensaje(String mensaje) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarTransaccion.mostrarMensaje.");
    }

    public void limpiarFormulario() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de FrmRegistrarTransaccion.limpiarFormulario.");
    }
}
