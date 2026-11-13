package pe.com.smylive.util;

/**
 * Validador.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * <li>Gestion de cobranza / Utilidades <code>AAAAAAGhM9/mnw2hjAE=</code></li>
 * </ul>
 */
public class Validador {

    public boolean esDniValido(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de Validador.esDniValido.");
    }

    public boolean esMontoValido(double monto) {
        return Double.isFinite(monto) && monto > 0;
    }
}
