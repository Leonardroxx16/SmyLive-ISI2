package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.DerivacionBean;

/**
 * DerivacionDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DAO <code>AAAAAAGhMesTAsaka1k=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarDerivacion <code>AAAAAAGhNBZSFujStcw=</code></li>
 * </ul>
 */
public class DerivacionDAO implements IDerivacionDAO {
    private Connection cn;

    @Override
    public boolean registrarDerivacion(DerivacionBean derivacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.registrarDerivacion.");
    }

    @Override
    public boolean modificarDerivacion(DerivacionBean derivacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.modificarDerivacion.");
    }

    @Override
    public boolean actualizarEstadoDerivacion(int idDerivacion, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.actualizarEstadoDerivacion.");
    }

    @Override
    public boolean omitirDatosContactoPaciente(int idDerivacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.omitirDatosContactoPaciente.");
    }

    @Override
    public DerivacionBean buscarDerivacionPorId(int idDerivacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.buscarDerivacionPorId.");
    }

    @Override
    public List<DerivacionBean> listarDerivacionesPorPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.listarDerivacionesPorPaciente.");
    }

    @Override
    public List<DerivacionBean> listarDerivacionesPorEstado(String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.listarDerivacionesPorEstado.");
    }

    @Override
    public String obtenerUltimoCodigoDerivacion() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.obtenerUltimoCodigoDerivacion.");
    }

    @Override
    public boolean cancelarDerivacion(int idDerivacion, String motivoCancelacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de DerivacionDAO.cancelarDerivacion.");
    }
}
