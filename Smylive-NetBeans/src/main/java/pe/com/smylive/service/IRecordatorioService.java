package pe.com.smylive.service;

import java.util.ArrayList;
import java.util.Date;
import pe.com.smylive.bean.CitaBean;
import pe.com.smylive.bean.RecordatorioBean;

/**
 * IRecordatorioService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * <li>Gestion de Cita para el paciente / Interfaces <code>AAAAAAGhM9Q+p8M/+5M=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IRecordatorioDAO recordatorioDAO</code>.</p>
 */
public interface IRecordatorioService {

    public void registrarEnvioRecordatorio(RecordatorioBean r);

    public ArrayList<CitaBean> consultarCitasPendientesRecordatorio(Date fechaManana);

    public void cambiarEstadoEnvio(int idRecordatorio, String estado);
}
