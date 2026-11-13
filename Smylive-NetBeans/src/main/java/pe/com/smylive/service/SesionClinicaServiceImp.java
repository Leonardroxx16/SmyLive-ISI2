package pe.com.smylive.service;

import pe.com.smylive.bean.SesionClinicaBean;
import pe.com.smylive.dao.SesionClinicaDAO;

/**
 * SesionClinicaServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Historia Clinica / Clases <code>AAAAAAGhM+3lv2FG9JM=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * </ul>
 */
public class SesionClinicaServiceImp implements ISesionClinicaService {
    private SesionClinicaDAO sesionClinicaDAO = new SesionClinicaDAO();

    public boolean registrarEvolucionClinica(SesionClinicaBean s) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaServiceImp.registrarEvolucionClinica.");
    }

    public boolean actualizarOdontograma(int idHistoria, String pieza, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaServiceImp.actualizarOdontograma.");
    }

    public boolean validarDatosSesion(SesionClinicaBean s) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de SesionClinicaServiceImp.validarDatosSesion.");
    }
}
