package pe.com.smylive.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import pe.com.smylive.web.VistasHttp;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import pe.com.smylive.bean.EvaluacionEspecialistaBean;
import pe.com.smylive.service.EvaluacionEspecialistaServiceImp;
import pe.com.smylive.service.IEvaluacionEspecialistaService;

/**
 * EvaluacionEspecialistaServlet.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores <code>AAAAAAGhMegayoYQ0HI=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEvaluacion <code>AAAAAAGhNBZbR+1wqQI=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Atencion de consultas externas / Controladores. Sin asociación de actor trazable a esta clase.</li>
 * <li>Atencion de consultas externas / DC_RegistrarEvaluacion. AS Asistente Dental (vía frmRegistrarEvaluacion); AS Especialista_Externo (vía registrarEvaluacionEspecialista.jsp); AS Recepcionista (vía frmRegistrarEvaluacion).</li>
 * </ul>
 */
@WebServlet("/EvaluacionEspecialistaServlet")
public class EvaluacionEspecialistaServlet extends HttpServlet implements IEvaluacionEspecialistaService {

    public EvaluacionEspecialistaServlet() {
    }

    public void doGet() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaServlet.doGet.");
    }

    public void doPost() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de EvaluacionEspecialistaServlet.doPost.");
    }

    @Override
    public void registrarEvaluacion(EvaluacionEspecialistaBean e) {
        new EvaluacionEspecialistaServiceImp().registrarEvaluacion(e);
    }

    @Override
    public EvaluacionEspecialistaBean consultarEvaluacionPorDerivacion(int idDerivacion) {
        return new EvaluacionEspecialistaServiceImp().consultarEvaluacionPorDerivacion(idDerivacion);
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
