package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.EspecialistaBean;

/**
 * EspecialistaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DAO <code>AAAAAAGhMesTAsaka1k=</code></li>
 * <li>Atencion de consultas externas / DC_ConsultarEspecialistas <code>AAAAAAGhMehOE4qv07s=</code></li>
 * </ul>
 */
public class EspecialistaDAO implements IEspecialistaDAO {
    private Connection cn;

    @Override
    public boolean registrarEspecialista(EspecialistaBean especialista) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.registrarEspecialista.");
    }

    @Override
    public boolean modificarEspecialista(EspecialistaBean especialista) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.modificarEspecialista.");
    }

    @Override
    public boolean actualizarEstadoEspecialista(int idPersonalMedico, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.actualizarEstadoEspecialista.");
    }

    @Override
    public EspecialistaBean buscarPorId(int idPersonalMedico) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.buscarPorId.");
    }

    @Override
    public List<EspecialistaBean> listarEspecialistasAutorizados() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.listarEspecialistasAutorizados.");
    }

    @Override
    public List<EspecialistaBean> buscarPorEspecialidad(String especialidad) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.buscarPorEspecialidad.");
    }

    @Override
    public List<EspecialistaBean> buscarPorEspecialidadYNombre(String especialidad, String nombre) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.buscarPorEspecialidadYNombre.");
    }

    @Override
    public List<String> obtenerEspecialidadesDisponibles() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.obtenerEspecialidadesDisponibles.");
    }

    @Override
    public boolean eliminarEspecialista(int idPersonalMedico) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EspecialistaDAO.eliminarEspecialista.");
    }
}
