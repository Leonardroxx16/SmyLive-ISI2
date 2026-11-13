package pe.com.smylive.dao;

import java.util.List;
import pe.com.smylive.bean.EspecialistaBean;

/**
 * IEspecialistaDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de EspecialistaDAO.</p>
 */
public interface IEspecialistaDAO {

    public boolean registrarEspecialista(EspecialistaBean especialista);

    public boolean modificarEspecialista(EspecialistaBean especialista);

    public boolean actualizarEstadoEspecialista(int idPersonalMedico, String estado);

    public EspecialistaBean buscarPorId(int idPersonalMedico);

    public List<EspecialistaBean> listarEspecialistasAutorizados();

    public List<EspecialistaBean> buscarPorEspecialidad(String especialidad);

    public List<EspecialistaBean> buscarPorEspecialidadYNombre(String especialidad, String nombre);

    public List<String> obtenerEspecialidadesDisponibles();

    public boolean eliminarEspecialista(int idPersonalMedico);
}
