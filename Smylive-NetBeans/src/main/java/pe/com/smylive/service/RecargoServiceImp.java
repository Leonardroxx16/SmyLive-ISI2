package pe.com.smylive.service;

import pe.com.smylive.bean.RecargoBean;
import pe.com.smylive.dao.RecargoDAO;

/**
 * RecargoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de cobranza / Clases <code>AAAAAAGhM9/v/xI/Two=</code></li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS <code>AAAAAAGhTUZssYntdoU=</code></li>
 * <li>Gestion de horarios / DC_CalcularRecargoComisionBancaria <code>AAAAAAGhTWJ2eh57u8I=</code></li>
 * </ul>
 */
public class RecargoServiceImp implements IRecargoService {
    private RecargoDAO recargoDAO = new RecargoDAO();

    public RecargoBean calcularRecargoComision(double monto, String tipoTarjeta) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoServiceImp.calcularRecargoComision.");
    }

    public double calcularTotalConRecargo(double monto, double recargo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecargoServiceImp.calcularTotalConRecargo.");
    }
}
