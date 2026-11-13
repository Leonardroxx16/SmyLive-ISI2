package pe.com.smylive.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.CitaBean;

/**
 * ICitaDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de CitaDAO.</p>
 */
public interface ICitaDAO {

    public boolean registrarCita(CitaBean cita);

    public CitaBean obtenerCitaPorId(int idCita);

    public ArrayList<CitaBean> listarCitasPorPaciente(int idPaciente);

    public ArrayList<CitaBean> listarCitasPorFechaYSede(Date fecha, int idSede);

    public boolean actualizarEstadoCita(int idCita, String nuevoEstado);

    public boolean reprogramarCita(int idCita, Date nuevaFecha, String nuevaHora);

    public boolean cancelarCita(int idCita, String motivoCancelacion);

    public String obtenerUltimoCodigoCita();

    public CitaBean buscarCitaPorId(int idCita);

    public List<CitaBean> listarCitasPorHorario(int idHorario);

    public CitaBean buscarPorId(int idCita);

    public List<CitaBean> listarPorHorario(int idHorario);

    public boolean existeCitaActiva(int idHorario);

    public boolean actualizarHorario(int idCita, int idHorarioDestino);
}
