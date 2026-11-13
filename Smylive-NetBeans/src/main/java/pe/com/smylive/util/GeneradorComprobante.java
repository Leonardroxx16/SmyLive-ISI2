package pe.com.smylive.util;

import pe.com.smylive.bean.ComprobantePago;

/**
 * GeneradorComprobante.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Utilidades <code>AAAAAAGhM9/mnw2hjAE=</code></li>
 * </ul>
 */
public class GeneradorComprobante {

    public boolean generarPDF(ComprobantePago c) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de GeneradorComprobante.generarPDF.");
    }

    public double calcularIGV(double monto) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de GeneradorComprobante.calcularIGV.");
    }
}
