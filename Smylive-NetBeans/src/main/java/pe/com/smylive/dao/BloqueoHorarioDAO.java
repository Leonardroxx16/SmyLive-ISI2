package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.List;
import pe.com.smylive.bean.BloqueoHorarioBean;

/**
 * BloqueoHorarioDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / DAO <code>AAAAAAGhNAF0ZshsFPo=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * </ul>
 */
public class BloqueoHorarioDAO {
    private Connection cn;

    public boolean registrar(BloqueoHorarioBean bloqueo) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de BloqueoHorarioDAO.registrar.");
    }

    public List<BloqueoHorarioBean> listarPorHorario(int idHorario) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de BloqueoHorarioDAO.listarPorHorario.");
    }
}
