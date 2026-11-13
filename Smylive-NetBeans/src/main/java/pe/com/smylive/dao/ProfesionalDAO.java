package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.ProfesionalBean;

/**
 * ProfesionalDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / DAO <code>AAAAAAGhNAF0ZshsFPo=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * </ul>
 */
public class ProfesionalDAO {
    private Connection cn;

    public List<ProfesionalBean> listarActivos() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProfesionalDAO.listarActivos.");
    }

    public ProfesionalBean buscarPorId(int idProfesional) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ProfesionalDAO.buscarPorId.");
    }
}
