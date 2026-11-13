package pe.com.smylive.service;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.RecordatorioBean;
import pe.com.smylive.dao.RecordatorioDAO;

/**
 * RecordatorioServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Clases <code>AAAAAAGhM9Qw4L6h/S8=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * </ul>
 * <p>Realizaciones UML con retornos incompatibles: pe.com.smylive.service.IRecordatorioService.</p>
 */
public class RecordatorioServiceImp {
    private RecordatorioDAO recordatorioDAO = new RecordatorioDAO();

    public RecordatorioServiceImp() {
    }

    public boolean registrarEnvioRecordatorio(RecordatorioBean r) {
        return recordatorioDAO.registrarEnvioRecordatorio(r);
    }

    public List<CitaBean> consultarCitasPendientesRecordatorio(Date fechaManana) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioServiceImp.consultarCitasPendientesRecordatorio.");
    }

    public boolean cambiarEstadoEnvio(int idRecordatorio, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioServiceImp.cambiarEstadoEnvio.");
    }
}
