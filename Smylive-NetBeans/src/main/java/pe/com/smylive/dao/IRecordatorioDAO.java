package pe.com.smylive.dao;

import java.util.ArrayList;
import java.util.Date;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.RecordatorioBean;

/**
 * IRecordatorioDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de RecordatorioDAO.</p>
 */
public interface IRecordatorioDAO {

    public boolean registrarEnvioRecordatorio(RecordatorioBean recordatorio);

    public ArrayList<CitaBean> listarCitasPendientesRecordatorio(Date fechaManana);

    public boolean actualizarEstadoEnvio(int idRecordatorio, String estado);
}
