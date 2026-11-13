package pe.com.smylive.dao;

import java.util.List;
import pe.com.smylive.bean.DerivacionBean;

/**
 * IDerivacionDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de DerivacionDAO.</p>
 */
public interface IDerivacionDAO {

    public boolean registrarDerivacion(DerivacionBean derivacion);

    public boolean modificarDerivacion(DerivacionBean derivacion);

    public boolean actualizarEstadoDerivacion(int idDerivacion, String estado);

    public boolean omitirDatosContactoPaciente(int idDerivacion);

    public DerivacionBean buscarDerivacionPorId(int idDerivacion);

    public List<DerivacionBean> listarDerivacionesPorPaciente(int idPaciente);

    public List<DerivacionBean> listarDerivacionesPorEstado(String estado);

    public String obtenerUltimoCodigoDerivacion();

    public boolean cancelarDerivacion(int idDerivacion, String motivoCancelacion);
}
