package pe.com.smylive.service;

import pe.com.smylive.bean.DevolucionBean;
import pe.com.smylive.bean.RecepcionBean;
import pe.com.smylive.dao.RecepcionDAO;

/**
 * RecepcionServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Compra de Insumos Dentales / Clases <code>AAAAAAGhM+f5bUn+T3M=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * </ul>
 */
public class RecepcionServiceImp implements IRecepcionService {
    private RecepcionDAO recepcionDAO = new RecepcionDAO();

    public boolean registrarRecepcion(RecepcionBean r) {
        return recepcionDAO.registrarRecepcion(r);
    }

    public boolean validarCantidadRecibida(int cantidad) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecepcionServiceImp.validarCantidadRecibida.");
    }

    public boolean registrarDevolucion(DevolucionBean d) {
        return recepcionDAO.registrarDevolucion(d);
    }

    public boolean validarMotivoDevolucion(String motivo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecepcionServiceImp.validarMotivoDevolucion.");
    }
}
