package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.EstudioRadiograficoBean;
import pe.com.smylive.bean.HistoriaClinicaBean;
import pe.com.smylive.bean.SesionClinicaBean;

/**
 * HistoriaClinicaDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / DAO <code>AAAAAAGhM+37pmqCEDM=</code></li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhTU7eAcWKnGQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica <code>AAAAAAGhTU7wgcr0UiY=</code></li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica <code>AAAAAAGhM/DPhoGbobw=</code></li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha <code>AAAAAAGhTU8C2NBeUkQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 */
public class HistoriaClinicaDAO {
    private Connection cn;

    public HistoriaClinicaBean buscarPorDni(String dni) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.buscarPorDni.");
    }

    public HistoriaClinicaBean buscarPorNroHistoria(String nroHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.buscarPorNroHistoria.");
    }

    public HistoriaClinicaBean buscarPorId(int idHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.buscarPorId.");
    }

    public List<HistoriaClinicaBean> listarPorApellidos(String apellidos) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.listarPorApellidos.");
    }

    public boolean registrarEstudio(EstudioRadiograficoBean e) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.registrarEstudio.");
    }

    public List<EstudioRadiograficoBean> listarEstudiosPorHistoria(int idHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.listarEstudiosPorHistoria.");
    }

    public boolean registrarHistoria(HistoriaClinicaBean h) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.registrarHistoria.");
    }

    public HistoriaClinicaBean buscarPorIdPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.buscarPorIdPaciente.");
    }

    public String obtenerUltimoNroHistoria() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.obtenerUltimoNroHistoria.");
    }

    public List<SesionClinicaBean> listarSesionesPorHistoria(int idHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaDAO.listarSesionesPorHistoria.");
    }
}
