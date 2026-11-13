package pe.com.smylive.view;

/**
 * frmMenuPrincipal.
 * <p>Diagramas de diseño:</p>
 * <ul>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia <code>AAAAAAGhTV8omu290oQ=</code></li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica <code>AAAAAAGhM/jtrbWzrms=</code></li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno <code>AAAAAAGhTV893fMnbp4=</code></li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica <code>AAAAAAGhTV76tOK8zNo=</code></li>
 * <li>Gestion de Agendar cita / Vista <code>AAAAAAGhM/jQNqIvRsw=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarCatalogoProveedoresAutorizados <code>AAAAAAGhTUtiP6pwfwE=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede <code>AAAAAAGhTUtSTqUGbgg=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos <code>AAAAAAGhTUuEnbVEeJ0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor <code>AAAAAAGhTUtA1Z+cKPY=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago <code>AAAAAAGhTUtzBK/at9E=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario <code>AAAAAAGhTUsunJoyYR0=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento <code>AAAAAAGhM+T0hjwJ2Tc=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds <code>AAAAAAGhTUuWIbquq+o=</code></li>
 * <li>Gestion de Compra de Insumos Dentales / Vista <code>AAAAAAGhM+TYXy4vzuQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico <code>AAAAAAGhTU7eAcWKnGQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica <code>AAAAAAGhTU7wgcr0UiY=</code></li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica <code>AAAAAAGhM/DPhoGbobw=</code></li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha <code>AAAAAAGhTU8C2NBeUkQ=</code></li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma <code>AAAAAAGhTU7QuMAgdFs=</code></li>
 * <li>Gestion de Historia Clinica / Vista <code>AAAAAAGhM/C9L3hfhEA=</code></li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS <code>AAAAAAGhTUZssYntdoU=</code></li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta <code>AAAAAAGhTUZRG38ZLog=</code></li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico <code>AAAAAAGhTUZd2YSDIUg=</code></li>
 * <li>Gestion de cobranza / DC_GenerarReporte <code>AAAAAAGhTUYsoXmC8qA=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo <code>AAAAAAGhTUaDCY9XOqI=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta <code>AAAAAAGhTUaS+pTBB94=</code></li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion <code>AAAAAAGhM+ESjiTAAc8=</code></li>
 * <li>Gestion de cobranza / Vista <code>AAAAAAGhM+EB3xuEeDc=</code></li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo <code>AAAAAAGhNAGkhd+CKAA=</code></li>
 * <li>Gestion de horarios / Vista <code>AAAAAAGhNAGPptZGfwI=</code></li>
 * </ul>
 * <p>Actores por caso de uso:</p>
 * <ul>
 * <li>Gestion de Agendar cita / DC_BloquearAgendaAtencionEmergencia. AS Recepcionista (vía frmGestionarDisponibilidadSemanal).</li>
 * <li>Gestion de Agendar cita / DC_ConsultarCalendarioDisponibilidadClinica. AS Asistente Dental (vía frmConsultarDisponibilidad); AS Paciente (vía frmConsultarDisponibilidad); AS Recepcionista (vía frmConsultarDisponibilidad).</li>
 * <li>Gestion de Agendar cita / DC_GestionarAgendaEspecialistaExterno. AS Asistente Dental (vía frmGestionarDisponibilidadSemanal); AS Especialista_Externo (vía frmGestionarDisponibilidadSemanal); AS Recepcionista (vía frmGestionarDisponibilidadSemanal).</li>
 * <li>Gestion de Agendar cita / DC_RegistrarAgendamientoCitaClinica. AS Asistente Dental (vía frmConsultarDisponibilidad); AS Paciente (vía frmRegistrarCita); AS Recepcionista (vía frmConsultarDisponibilidad).</li>
 * <li>Gestion de Agendar cita / Vista. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarCatalogoProveedoresAutorizados. AS Recepcionista (vía frmConsultarCatalogoProveedores).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_ConsultarReporteStockCriticoSede. AS Asistente Dental (vía frmConsultarStock); AS Recepcionista (vía frmConsultarStock).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_DevolverInsumosDefectuosos. AS Recepcionista (vía frmDevolverInsumosDefectuosos).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_GenerarOrdenCompraProveedor. AS Asistente Dental (vía frmGenerarOrdenCompra); AS Recepcionista (vía frmGenerarOrdenCompra).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarComprobantePago. AS Recepcionista (vía frmRegistrarComprobantePago).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRecepcionIngresoInventario. AS Asistente Dental (vía frmRegistrarRecepcionInsumos); AS Recepcionista (vía frmRegistrarRecepcionInsumos).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarRequerimientoReabastecimiento. AS Asistente Dental (vía frmRegistrarRequerimiento); AS Recepcionista (vía frmRegistrarRequerimiento).</li>
 * <li>Gestion de Compra de Insumos Dentales / DC_RegistrarTrasladoAsignacionInsumosEntreSeds. AS Asistente Dental (vía frmRegistrarTrasladoInsumos); AS Recepcionista (vía frmRegistrarTrasladoInsumos).</li>
 * <li>Gestion de Compra de Insumos Dentales / Vista. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de Historia Clinica / DC_AdjuntarEstudioRadiografico. AS Odontologa (vía frmGestionarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_AperturarHistoriaClinica. AS Odontologa (vía frmGestionarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_BuscarConsultarHistoriaClinica. AS Asistente Dental (vía frmConsultarHistoriaClinica); AS Odontologa (vía frmConsultarHistoriaClinica); AS Recepcionista (vía frmConsultarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_ExportarImprimirFicha. AS Odontologa (vía frmMostrarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / DC_RegistrarEvolucionClinicaOdontograma. AS Odontologa (vía frmGestionarHistoriaClinica).</li>
 * <li>Gestion de Historia Clinica / Vista. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de cobranza / DC_CalcularRecargoComisionBancariaPOS. AS Recepcionista (vía frmProcesarPagoTarjeta); POS  (vía frmProcesarPagoTarjeta).</li>
 * <li>Gestion de cobranza / DC_ConsultarEstadodeCuenta. AS Recepcionista (vía frmConsultarSaldo).</li>
 * <li>Gestion de cobranza / DC_EmitirComprobantePagoElectronico. AS Recepcionista (vía frmEmitirComprobante).</li>
 * <li>Gestion de cobranza / DC_GenerarReporte. AS Asistente Dental (vía frmGenerarReporte); AS Recepcionista (vía frmGenerarReporte).</li>
 * <li>Gestion de cobranza / DC_RegistrarPagoEfectivo. AS Recepcionista (vía frmRegistrarPago).</li>
 * <li>Gestion de cobranza / DC_RegistrarPagoTarjeta. AS Recepcionista (vía frmProcesarPagoTarjeta); POS  (vía frmProcesarPagoTarjeta).</li>
 * <li>Gestion de cobranza / DC_RegistrarTransaccion. AS Asistente Dental (vía frmRegistrarPago); AS Paciente (vía frmRegistrarPago); AS Recepcionista (vía frmRegistrarPago).</li>
 * <li>Gestion de cobranza / Vista. Sin asociación de actor trazable a esta clase.</li>
 * <li>Gestion de horarios / DC_ProgramarAgendaAtencionOdontologo. AS Especialista_Externo (vía frmGestionarDisponibilidadSemanal); AS Odontologa (vía frmGestionarDisponibilidadSemanal).</li>
 * <li>Gestion de horarios / Vista. Sin asociación de actor trazable a esta clase.</li>
 * </ul>
 */
public class frmMenuPrincipal {

    public void abrirGestionHorarios() {
        throw new UnsupportedOperationException("El DCD no especifica la implementación de frmMenuPrincipal.abrirGestionHorarios.");
    }
}
