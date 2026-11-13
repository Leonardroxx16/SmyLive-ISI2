package pe.com.smylive.dao;

import java.util.ArrayList;
import pe.com.smylive.bean.PacienteBean;

/**
 * IPacienteDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de PacienteDAO.</p>
 */
public interface IPacienteDAO {

    public PacienteBean buscarPorDni(String dni);

    public ArrayList<PacienteBean> buscarPorNombres(String nombres, String apellidos);

    public int registrarPacienteRapido(PacienteBean paciente);

    public PacienteBean buscarPacientePorDni(String dni);

    public PacienteBean buscarPacientePorId(int idPaciente);
}
