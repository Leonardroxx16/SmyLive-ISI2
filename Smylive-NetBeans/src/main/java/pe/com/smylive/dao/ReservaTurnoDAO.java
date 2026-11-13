package pe.com.smylive.dao;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import pe.com.smylive.bean.ReservaTurnoBean;

/**
 * ReservaTurnoDAO.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / DAO <code>AAAAAAGhM9SvEMffFDs=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ConsultarDisponibilidadHorarios <code>AAAAAAGhTKvwGzi8Y74=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * </ul>
 */
public class ReservaTurnoDAO implements IReservaTurnoDAO {
    private Connection cn;

    public ReservaTurnoDAO() {
    }

    @Override
    public ArrayList<ReservaTurnoBean> consultarHorariosDisponibles(Date fecha, int idPersonalMedico, int idSede) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReservaTurnoDAO.consultarHorariosDisponibles.");
    }

    @Override
    public boolean reservarTurno(int idReserva) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReservaTurnoDAO.reservarTurno.");
    }

    @Override
    public boolean liberarTurno(int idReserva) {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReservaTurnoDAO.liberarTurno.");
    }
}
