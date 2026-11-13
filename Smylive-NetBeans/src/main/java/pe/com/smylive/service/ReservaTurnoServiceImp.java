package pe.com.smylive.service;

import java.util.Date;
import java.util.List;
import pe.com.smylive.bean.ReservaTurnoBean;
import pe.com.smylive.dao.ReservaTurnoDAO;

/**
 * ReservaTurnoServiceImp.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Clases <code>AAAAAAGhM9Qw4L6h/S8=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ConsultarDisponibilidadHorarios <code>AAAAAAGhTKvwGzi8Y74=</code></li>
 * </ul>
 * <p>Realizaciones UML con retornos incompatibles: pe.com.smylive.service.IReservaTurnoService.</p>
 */
public class ReservaTurnoServiceImp {
    private ReservaTurnoDAO reservaDAO = new ReservaTurnoDAO();

    public ReservaTurnoServiceImp() {
    }

    public List<ReservaTurnoBean> consultarHorariosDisponibles(Date fecha, int idPersonalMedico, int idSede) {
        return reservaDAO.consultarHorariosDisponibles(fecha, idPersonalMedico, idSede);
    }

    public boolean reservarTurno(int idReserva) {
        return reservaDAO.reservarTurno(idReserva);
    }

    public boolean liberarTurno(int idReserva) {
        return reservaDAO.liberarTurno(idReserva);
    }
}
