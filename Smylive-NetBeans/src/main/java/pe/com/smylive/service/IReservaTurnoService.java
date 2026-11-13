package pe.com.smylive.service;

import java.util.ArrayList;
import java.util.Date;
import pe.com.smylive.bean.ReservaTurnoBean;

/**
 * IReservaTurnoService.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / DC_ConsultarDisponibilidadHorarios <code>AAAAAAGhTKvwGzi8Y74=</code></li>
 * <li>Gestion de Cita para el paciente / Interfaces <code>AAAAAAGhM9Q+p8M/+5M=</code></li>
 * </ul>
 * <p>Atributos UML de instancia: <code>IReservaTurnoDAO reservaDAO</code>.</p>
 */
public interface IReservaTurnoService {

    public ArrayList<ReservaTurnoBean> consultarHorariosDisponibles(Date fecha, int idPersonalMedico, int idSede);

    public void reservarTurno(int idReserva);

    public void liberarTurno(int idReserva);
}
