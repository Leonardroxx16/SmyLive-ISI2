package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.RecordatorioBean;

/**
 * RecordatorioDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / DAO <code>AAAAAAGhM9SvEMffFDs=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * </ul>
 */
public class RecordatorioDAO implements IRecordatorioDAO {
    private Connection cn;

    public RecordatorioDAO() {
    }

    @Override
    public boolean registrarEnvioRecordatorio(RecordatorioBean recordatorio) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioDAO.registrarEnvioRecordatorio.");
    }

    @Override
    public ArrayList<CitaBean> listarCitasPendientesRecordatorio(Date fechaManana) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioDAO.listarCitasPendientesRecordatorio.");
    }

    @Override
    public boolean actualizarEstadoEnvio(int idRecordatorio, String estado) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de RecordatorioDAO.actualizarEstadoEnvio.");
    }
}
