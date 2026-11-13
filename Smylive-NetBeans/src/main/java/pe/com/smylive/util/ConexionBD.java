package pe.com.smylive.util;

import java.sql.Connection;
import java.sql.SQLException;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

/**
 * ConexionBD.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Atencion de consultas externas / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhNBZjB/IO99w=</code></li>
 * <li>Atencion de consultas externas / DC_ConsultarEspecialistas <code>AAAAAAGhMehOE4qv07s=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarDerivacion <code>AAAAAAGhNBZSFujStcw=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEstudioRadiografico <code>AAAAAAGhNcRzsXCLMYc=</code></li>
 * <li>Atencion de consultas externas / DC_RegistrarEvaluacion <code>AAAAAAGhNBZbR+1wqQI=</code></li>
 * <li>Atencion de consultas externas / Utilidades <code>AAAAAAGhM8qej7nmLNA=</code></li>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica <code>AAAAAAGhM/jtrbWzrms=</code></li>
 * <li>Gestion de Agendar cita / DC_EmitirConfirmacionCita <code>AAAAAAGhTV8ZLehTIjE=</code></li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno <code>AAAAAAGhTV893fMnbp4=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Agendar cita / Utilidades <code>AAAAAAGhM/eMj52O61I=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ConsultarDisponibilidadHorarios <code>AAAAAAGhTKvwGzi8Y74=</code></li>
 * <li>Gestion de Cita para el paciente / DC_GestionarConfirmacionRecordatorioCita <code>AAAAAAGhTKvdiTNSueY=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarAsistenciaoInasistenciadePaciente <code>AAAAAAGhTKssZS3nWdw=</code></li>
 * <li>Gestion de Cita para el paciente / DC_RegistrarCitaDental <code>AAAAAAGhM8o1z7VI14M=</code></li>
 * <li>Gestion de Cita para el paciente / DC_ReprogrmaroCancelarCita <code>AAAAAAGhTKwAZD4m7OQ=</code></li>
 * <li>Gestion de Cita para el paciente / Utilidades <code>AAAAAAGhM9TIB9EbpKY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarCatalogoProveedoresAutorizados <code>AAAAAAGhTUtiP6pwfwE=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede <code>AAAAAAGhTUtSTqUGbgg=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago <code>AAAAAAGhTUtzBK/at9E=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento <code>AAAAAAGhM+T0hjwJ2Tc=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds <code>AAAAAAGhTUuWIbquq+o=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / Utilidades <code>AAAAAAGhM+h591x4vR8=</code></li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhTU7eAcWKnGQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica <code>AAAAAAGhTU7wgcr0UiY=</code></li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica <code>AAAAAAGhM/DPhoGbobw=</code></li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha <code>AAAAAAGhTU8C2NBeUkQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * <li>Gestion de Historia Clinica / Utilidades <code>AAAAAAGhM+4Pj3O+a+I=</code></li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS <code>AAAAAAGhTUZssYntdoU=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_GenerarReporte <code>AAAAAAGhTUYsoXmC8qA=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccionn <code>AAAAAAGhV9jm86kD6ps=</code></li>
 * <li>Gestion de cobranza / Utilidades <code>AAAAAAGhM9/mnw2hjAE=</code></li>
 * <li>Gestion de horarios / DC_CalcularRecargoComisionBancaria <code>AAAAAAGhTWJ2eh57u8I=</code></li>
 * <li>Gestion de horarios / DC_ConsultarEstadoCuentaSaldoPendiente <code>AAAAAAGhTWJUJhOnf1k=</code></li>
 * <li>Gestion de horarios / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTWJj6RkR8lY=</code></li>
 * <li>Gestion de horarios / DC_GestionarReprogramacionMasivaCitasCambioAgenda <code>AAAAAAGhTWINr/3/ass=</code></li>
 * <li>Gestion de horarios / DC_ModificarBloquearTurnosAtencion <code>AAAAAAGhTWHu7viV9W0=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoEfectivo <code>AAAAAAGhTWIgVgNpOsA=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTarjeta <code>AAAAAAGhTWJC+Q492Og=</code></li>
 * <li>Gestion de horarios / DC_RegistrarPagoTratamiento <code>AAAAAAGhTWIzrgjTaO8=</code></li>
 * <li>Gestion de horarios / Utilidades <code>AAAAAAGhNAGF7tGo63s=</code></li>
 * <li>Gestion plan de tratamiento / DC_ActualizarodontogramaEvolucion <code>AAAAAAGhTK+jB1k+p7M=</code></li>
 * <li>Gestion plan de tratamiento / DC_DiagnosticarOdontogramaInicial <code>AAAAAAGhTK+GvU5qrow=</code></li>
 * <li>Gestion plan de tratamiento / DC_GenerarOrdenPagoAdelanto(50%) <code>AAAAAAGhTK/Z42QSpcM=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarAvanceSesionTratamiento <code>AAAAAAGhTK9nXkOWCN4=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarDecisiondelPlanTratamiento <code>AAAAAAGhM91XX/rufnw=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPlanTratamientoHistoriaClinica <code>AAAAAAGhTK94b0kAgNk=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarPresupuestoProcedimientos <code>AAAAAAGhTK+V31PUD8c=</code></li>
 * <li>Gestion plan de tratamiento / DC_RegistrarTratamientoOrdenSaldo50% <code>AAAAAAGhTK+wZF6oCE4=</code></li>
 * <li>Gestion plan de tratamiento / Utilidades <code>AAAAAAGhM9y+zu0Q2fk=</code></li>
 * </ul>
 */
public class ConexionBD {

    public Connection getConnection() {
        try {
            DataSource dataSource = InitialContext.doLookup("java:comp/env/jdbc/Smylive");
            return dataSource.getConnection();
        } catch (NamingException | SQLException e) {
            throw new IllegalStateException("No se pudo abrir el DataSource jdbc/Smylive.", e);
        }
    }

    public Connection getConexion() {
        return getConnection();
    }

    public void cerrar() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ConexionBD.cerrar.");
    }

    public void iniciarTransaccion() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ConexionBD.iniciarTransaccion.");
    }

    public void confirmarTransaccion() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ConexionBD.confirmarTransaccion.");
    }

    public void revertirTransaccion() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de ConexionBD.revertirTransaccion.");
    }
}
