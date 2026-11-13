package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.EstudioRadiograficoBean;

/**
 * EstudioRadiograficoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DAO <code>AAAAAAGhMesTAsaka1k=</code></li>
 * <li>Atencion de consultas externas / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhNBZjB/IO99w=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEstudioRadiografico <code>AAAAAAGhNcRzsXCLMYc=</code></li>
 * </ul>
 */
public class EstudioRadiograficoDAO implements IEstudioRadiograficoDAO {
    private Connection cn;

    @Override
    public boolean registrarEstudio(EstudioRadiograficoBean estudio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.registrarEstudio.");
    }

    @Override
    public boolean modificarEstudio(EstudioRadiograficoBean estudio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.modificarEstudio.");
    }

    @Override
    public boolean actualizarArchivoDigital(int idEstudio, String rutaArchivo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.actualizarArchivoDigital.");
    }

    @Override
    public boolean actualizarEstadoAnonimizado(int idEstudio, String estadoAnonimizado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.actualizarEstadoAnonimizado.");
    }

    @Override
    public EstudioRadiograficoBean buscarEstudioPorId(int idEstudio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.buscarEstudioPorId.");
    }

    @Override
    public List<EstudioRadiograficoBean> listarEstudiosPorHistoria(int idHistoriaClinica) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.listarEstudiosPorHistoria.");
    }

    @Override
    public List<EstudioRadiograficoBean> listarEstudiosPorDerivacion(int idDerivacion) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.listarEstudiosPorDerivacion.");
    }

    @Override
    public boolean eliminarEstudio(int idEstudio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EstudioRadiograficoDAO.eliminarEstudio.");
    }
}
