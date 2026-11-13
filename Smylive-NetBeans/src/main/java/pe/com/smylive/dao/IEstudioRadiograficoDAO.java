package pe.com.smylive.dao;

import java.util.List;
import pe.com.smylive.bean.EstudioRadiograficoBean;

/**
 * IEstudioRadiograficoDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de EstudioRadiograficoDAO.</p>
 */
public interface IEstudioRadiograficoDAO {

    public boolean registrarEstudio(EstudioRadiograficoBean estudio);

    public boolean modificarEstudio(EstudioRadiograficoBean estudio);

    public boolean actualizarArchivoDigital(int idEstudio, String rutaArchivo);

    public boolean actualizarEstadoAnonimizado(int idEstudio, String estadoAnonimizado);

    public EstudioRadiograficoBean buscarEstudioPorId(int idEstudio);

    public List<EstudioRadiograficoBean> listarEstudiosPorHistoria(int idHistoriaClinica);

    public List<EstudioRadiograficoBean> listarEstudiosPorDerivacion(int idDerivacion);

    public boolean eliminarEstudio(int idEstudio);
}
