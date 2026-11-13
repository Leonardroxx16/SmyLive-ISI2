package pe.com.smylive.service;

import java.util.List;
import pe.com.smylive.bean.EstudioRadiograficoBean;
import pe.com.smylive.bean.HistoriaClinicaBean;
import pe.com.smylive.dao.HistoriaClinicaDAO;

/**
 * HistoriaClinicaServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Clases <code>AAAAAAGhM+3lv2FG9JM=</code></li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhTU7eAcWKnGQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica <code>AAAAAAGhTU7wgcr0UiY=</code></li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica <code>AAAAAAGhM/DPhoGbobw=</code></li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha <code>AAAAAAGhTU8C2NBeUkQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 */
public class HistoriaClinicaServiceImp implements IHistoriaClinicaService {
    private HistoriaClinicaDAO historiaClinicaDAO = new HistoriaClinicaDAO();

    public List<HistoriaClinicaBean> buscarHistoriaClinica(String criterio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.buscarHistoriaClinica.");
    }

    public HistoriaClinicaBean consultarHistoriaClinica(int idHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.consultarHistoriaClinica.");
    }

    public boolean validarCriterioBusqueda(String criterio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.validarCriterioBusqueda.");
    }

    public boolean adjuntarEstudioRadiografico(EstudioRadiograficoBean e) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.adjuntarEstudioRadiografico.");
    }

    public boolean validarArchivoAdjunto(String nombreArchivo, long tamanio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.validarArchivoAdjunto.");
    }

    public List<EstudioRadiograficoBean> listarEstudiosPorHistoria(int idHistoria) {
        return historiaClinicaDAO.listarEstudiosPorHistoria(idHistoria);
    }

    public boolean aperturarHistoriaClinica(HistoriaClinicaBean h) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.aperturarHistoriaClinica.");
    }

    public String generarNroHistoria() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.generarNroHistoria.");
    }

    public boolean existeHistoriaPaciente(int idPaciente) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.existeHistoriaPaciente.");
    }

    public HistoriaClinicaBean obtenerFichaClinica(int idHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.obtenerFichaClinica.");
    }

    public boolean exportarFicha(int idHistoria, String formato) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.exportarFicha.");
    }

    public boolean imprimirFicha(int idHistoria) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de HistoriaClinicaServiceImp.imprimirFicha.");
    }
}
