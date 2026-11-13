package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * ReservaTurnoServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Controladores <code>AAAAAAGhM8opN7CqoJY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ConsultarDisponibilidadHorarios <code>AAAAAAGhTKvwGzi8Y74=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Cita para el paciente / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Cita para el paciente / DC_ConsultarDisponibilidadHorarios. AS Recepcionista (vía consultarHorarios.jsp).</li>
 * </ul>
 */
@WebServlet("/ReservaTurnoServlet")
public class ReservaTurnoServlet extends HttpServlet {

    public ReservaTurnoServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReservaTurnoServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReservaTurnoServlet.doPost.");
    }

    public void consultarHorariosDisponibles() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ReservaTurnoServlet.consultarHorariosDisponibles.");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        VistasHttp.mostrar(request, response);
    }
}
