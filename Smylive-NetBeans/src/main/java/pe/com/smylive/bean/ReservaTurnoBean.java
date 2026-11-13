package pe.com.smylive.bean;

import java.util.Date;

/**
 * ReservaTurnoBean.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Beans <code>AAAAAAGhM9S8t8x9sG0=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ConsultarDisponibilidadHorarios <code>AAAAAAGhTKvwGzi8Y74=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * </ul>
 */
public class ReservaTurnoBean {
    private int idReserva;
    private Date fechaTurno;
    private String horaInicio;
    private String horaFin;
    private String estadoDisponibilidad;
    private int idPersonalMedico;
    private int idSede;

    public ReservaTurnoBean() {
    }

    public ReservaTurnoBean(int idReserva, Date fechaTurno, String horaInicio, String horaFin, String estadoDisponibilidad) {
        this.idReserva = idReserva;
        this.fechaTurno = fechaTurno;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estadoDisponibilidad = estadoDisponibilidad;
    }

    public int getIdReserva() {
        return this.idReserva;
    }

    public void setIdReserva(int idReserva) {
        this.idReserva = idReserva;
    }

    public Date getFechaTurno() {
        return this.fechaTurno;
    }

    public void setFechaTurno(Date fechaTurno) {
        this.fechaTurno = fechaTurno;
    }

    public String getHoraInicio() {
        return this.horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return this.horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public String getEstadoDisponibilidad() {
        return this.estadoDisponibilidad;
    }

    public void setEstadoDisponibilidad(String estadoDisponibilidad) {
        this.estadoDisponibilidad = estadoDisponibilidad;
    }

    public int getIdPersonalMedico() {
        return this.idPersonalMedico;
    }

    public void setIdPersonalMedico(int idPersonalMedico) {
        this.idPersonalMedico = idPersonalMedico;
    }

    public int getIdSede() {
        return this.idSede;
    }

    public void setIdSede(int idSede) {
        this.idSede = idSede;
    }

    public ReservaTurnoBean(int idReserva, Date fechaTurno, String horaInicio, String horaFin, String estadoDisponibilidad, int idPersonalMedico, int idSede) {
        this.idReserva = idReserva;
        this.fechaTurno = fechaTurno;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.estadoDisponibilidad = estadoDisponibilidad;
        this.idPersonalMedico = idPersonalMedico;
        this.idSede = idSede;
    }
}
