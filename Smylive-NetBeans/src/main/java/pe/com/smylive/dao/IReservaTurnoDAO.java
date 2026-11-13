package pe.com.smylive.dao;

import java.util.ArrayList;
import java.util.Date;
import pe.com.smylive.bean.ReservaTurnoBean;

/**
 * IReservaTurnoDAO.
 * <p>Contrato referenciado por tipo en el MDJ y derivado de ReservaTurnoDAO.</p>
 */
public interface IReservaTurnoDAO {

    public ArrayList<ReservaTurnoBean> consultarHorariosDisponibles(Date fecha, int idPersonalMedico, int idSede);

    public boolean reservarTurno(int idReserva);

    public boolean liberarTurno(int idReserva);
}
