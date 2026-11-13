package pe.com.smylive.util;

import java.sql.Time;
import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.ProfesionalBean;

/**
 * ValidadorHorario.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * <li>Gestion de horarios / Utilidades <code>AAAAAAGhNAGF7tGo63s=</code></li>
 * </ul>
 */
public class ValidadorHorario {

    public boolean validarRango(Time inicio, Time fin) {
        return inicio != null && fin != null && inicio.before(fin);
    }

    public boolean validarFecha(Date fecha) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ValidadorHorario.validarFecha.");
    }

    public boolean detectarCruce(List<pe.com.smylive.bean.horarios.HorarioBean> horarios) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ValidadorHorario.detectarCruce.");
    }

    public boolean validarProfesionalActivo(ProfesionalBean profesional) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ValidadorHorario.validarProfesionalActivo.");
    }
}
