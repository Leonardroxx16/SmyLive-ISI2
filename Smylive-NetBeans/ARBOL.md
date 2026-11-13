# Árbol de Smylive para NetBeans

[Clases consolidadas](derivacion/DECISIONES.md#consolidación) · [Matriz de navegación](MATRIZ-VISTAS.md)

```text
Smylive-NetBeans/
├── derivacion
│   ├── vistas
│   │   ├── generar_vistas.py
│   │   ├── matriz.py
│   │   ├── pantallas.txt
│   │   └── portal.py
│   ├── DECISIONES.md
│   ├── generar.py
│   └── trazabilidad.json
├── src
│   └── main
│       ├── java
│       │   └── pe
│       │       └── com
│       │           └── smylive
│       │               ├── bean
│       │               │   ├── horarios
│       │               │   │   └── HorarioBean.java
│       │               │   ├── BloqueoHorarioBean.java
│       │               │   ├── CitaBean.java
│       │               │   ├── ComisionBancaria.java
│       │               │   ├── ComprobanteBean.java
│       │               │   ├── ComprobantePago.java
│       │               │   ├── ComprobantePagoBean.java
│       │               │   ├── CuentaPaciente.java
│       │               │   ├── DerivacionBean.java
│       │               │   ├── DetallePlanTratamientoBean.java
│       │               │   ├── DevolucionBean.java
│       │               │   ├── EspecialistaBean.java
│       │               │   ├── EstadoCuentaBean.java
│       │               │   ├── EstudioRadiograficoBean.java
│       │               │   ├── EvaluacionEspecialistaBean.java
│       │               │   ├── HistoriaClinicaBean.java
│       │               │   ├── HorarioBean.java
│       │               │   ├── InsumoBean.java
│       │               │   ├── NotificacionBean.java
│       │               │   ├── OdontogramaBean.java
│       │               │   ├── OrdenCompraBean.java
│       │               │   ├── OrdenPagoAdelantoBean.java
│       │               │   ├── OrdenTrabajoLaboratorio.java
│       │               │   ├── Paciente.java
│       │               │   ├── PacienteBean.java
│       │               │   ├── Pago.java
│       │               │   ├── PagoBean.java
│       │               │   ├── PagoEfectivo.java
│       │               │   ├── PagoTarjeta.java
│       │               │   ├── PlanTratamientoBean.java
│       │               │   ├── PresupuestoBean.java
│       │               │   ├── ProfesionalBean.java
│       │               │   ├── ProveedorBean.java
│       │               │   ├── RecargoBean.java
│       │               │   ├── RecargoComision.java
│       │               │   ├── RecepcionBean.java
│       │               │   ├── RecordatorioBean.java
│       │               │   ├── ReporteCobranza.java
│       │               │   ├── ReprogramacionBean.java
│       │               │   ├── RequerimientoBean.java
│       │               │   ├── ReservaTurnoBean.java
│       │               │   ├── SesionClinicaBean.java
│       │               │   ├── Transaccion.java
│       │               │   └── TrasladoBean.java
│       │               ├── dao
│       │               │   ├── BloqueoHorarioDAO.java
│       │               │   ├── CitaDAO.java
│       │               │   ├── ComisionBancariaDAOImpl.java
│       │               │   ├── ComprobanteDAO.java
│       │               │   ├── ComprobantePagoDAOImpl.java
│       │               │   ├── CuentaPacienteDAOImpl.java
│       │               │   ├── DerivacionDAO.java
│       │               │   ├── DetallePlanTratamientoDAO.java
│       │               │   ├── EspecialistaDAO.java
│       │               │   ├── EstadoCuentaDAO.java
│       │               │   ├── EstudioRadiograficoDAO.java
│       │               │   ├── EvaluacionEspecialistaDAO.java
│       │               │   ├── HistoriaClinicaDAO.java
│       │               │   ├── HorarioDAO.java
│       │               │   ├── ICitaDAO.java
│       │               │   ├── IComisionBancariaDAO.java
│       │               │   ├── IComprobantePagoDAO.java
│       │               │   ├── ICuentaPacienteDAO.java
│       │               │   ├── IDerivacionDAO.java
│       │               │   ├── IDetallePlanTratamientoDAO.java
│       │               │   ├── IEspecialistaDAO.java
│       │               │   ├── IEstudioRadiograficoDAO.java
│       │               │   ├── IEvaluacionEspecialistaDAO.java
│       │               │   ├── InsumoDAO.java
│       │               │   ├── IOdontogramaDAO.java
│       │               │   ├── IOrdenPagoAdelantoDAO.java
│       │               │   ├── IPacienteDAO.java
│       │               │   ├── IPagoDAO.java
│       │               │   ├── IPlanTratamientoDAO.java
│       │               │   ├── IPresupuestoDAO.java
│       │               │   ├── IRecordatorioDAO.java
│       │               │   ├── IReporteCobranzaDAO.java
│       │               │   ├── IReservaTurnoDAO.java
│       │               │   ├── ITransaccionDAO.java
│       │               │   ├── NotificacionDAO.java
│       │               │   ├── OdontogramaDAO.java
│       │               │   ├── OrdenCompraDAO.java
│       │               │   ├── OrdenPagoAdelantoDAO.java
│       │               │   ├── OrdenTrabajoLaboratorioDAO.java
│       │               │   ├── PacienteDAO.java
│       │               │   ├── PagoDAO.java
│       │               │   ├── PagoDAOImpl.java
│       │               │   ├── PlanTratamientoDAO.java
│       │               │   ├── PresupuestoDAO.java
│       │               │   ├── ProfesionalDAO.java
│       │               │   ├── ProveedorDAO.java
│       │               │   ├── RecargoDAO.java
│       │               │   ├── RecepcionDAO.java
│       │               │   ├── RecordatorioDAO.java
│       │               │   ├── ReporteCobranzaDAOImpl.java
│       │               │   ├── ReprogramacionDAO.java
│       │               │   ├── ReservaTurnoDAO.java
│       │               │   ├── SesionClinicaDAO.java
│       │               │   └── TransaccionDAOImpl.java
│       │               ├── service
│       │               │   ├── CitaServiceImp.java
│       │               │   ├── ComprobanteServiceImp.java
│       │               │   ├── DerivacionServiceImp.java
│       │               │   ├── EspecialistaServiceImp.java
│       │               │   ├── EstudioRadiograficoServiceImp.java
│       │               │   ├── EvaluacionEspecialistaServiceImp.java
│       │               │   ├── HistoriaClinicaServiceImp.java
│       │               │   ├── HorarioServiceImp.java
│       │               │   ├── ICitaService.java
│       │               │   ├── IComprobanteService.java
│       │               │   ├── IDerivacionService.java
│       │               │   ├── IEspecialistaService.java
│       │               │   ├── IEstudioRadiograficoService.java
│       │               │   ├── IEvaluacionEspecialistaService.java
│       │               │   ├── IHistoriaClinicaService.java
│       │               │   ├── IHorarioService.java
│       │               │   ├── IInsumoService.java
│       │               │   ├── INotificacionService.java
│       │               │   ├── InsumoServiceImp.java
│       │               │   ├── IOdontogramaService.java
│       │               │   ├── IOrdenCompraService.java
│       │               │   ├── IOrdenPagoAdelantoService.java
│       │               │   ├── IOrdenTrabajoLaboratorioService.java
│       │               │   ├── IPacienteService.java
│       │               │   ├── IPagoService.java
│       │               │   ├── IPlanTratamientoService.java
│       │               │   ├── IPresupuestoService.java
│       │               │   ├── IProveedorService.java
│       │               │   ├── IRecargoService.java
│       │               │   ├── IRecepcionService.java
│       │               │   ├── IRecordatorioService.java
│       │               │   ├── IReprogramacionService.java
│       │               │   ├── IReservaTurnoService.java
│       │               │   ├── ISesionClinicaService.java
│       │               │   ├── NotificacionServiceImp.java
│       │               │   ├── OdontogramaServiceImp.java
│       │               │   ├── OrdenCompraServiceImp.java
│       │               │   ├── OrdenPagoAdelantoServiceImp.java
│       │               │   ├── PacienteServiceImp.java
│       │               │   ├── PagoServiceImp.java
│       │               │   ├── PlanTratamientoServiceImp.java
│       │               │   ├── PresupuestoServiceImp.java
│       │               │   ├── ProveedorServiceImp.java
│       │               │   ├── RecargoServiceImp.java
│       │               │   ├── RecepcionServiceImp.java
│       │               │   ├── RecordatorioServiceImp.java
│       │               │   ├── ReprogramacionServiceImp.java
│       │               │   ├── ReservaTurnoServiceImp.java
│       │               │   └── SesionClinicaServiceImp.java
│       │               ├── util
│       │               │   ├── ConexionBD.java
│       │               │   ├── ExportadorArchivo.java
│       │               │   ├── GeneradorComprobante.java
│       │               │   ├── Validador.java
│       │               │   ├── ValidadorHorario.java
│       │               │   └── WhatsAppGateway.java
│       │               ├── controller
│       │               │   ├── CitaServlet.java
│       │               │   ├── ComprobanteController.java
│       │               │   ├── ComprobanteServlet.java
│       │               │   ├── DerivacionServlet.java
│       │               │   ├── EspecialistaServlet.java
│       │               │   ├── EstadoCuentaController.java
│       │               │   ├── EstudioRadiograficoServlet.java
│       │               │   ├── EvaluacionEspecialistaServlet.java
│       │               │   ├── HistoriaClinicaServlet.java
│       │               │   ├── HorarioServlet.java
│       │               │   ├── InsumoServlet.java
│       │               │   ├── OdontogramaServlet.java
│       │               │   ├── OrdenCompraServlet.java
│       │               │   ├── OrdenPagoAdelantoServlet.java
│       │               │   ├── PacienteServlet.java
│       │               │   ├── PagoEfectivoController.java
│       │               │   ├── PagoServlet.java
│       │               │   ├── PagoTarjetaController.java
│       │               │   ├── PlanTratamientoServlet.java
│       │               │   ├── PresupuestoServlet.java
│       │               │   ├── ProveedorServlet.java
│       │               │   ├── RecargoComisionController.java
│       │               │   ├── RecargoServlet.java
│       │               │   ├── RecepcionServlet.java
│       │               │   ├── RecordatorioServlet.java
│       │               │   ├── ReporteCobranzaController.java
│       │               │   ├── ReprogramacionServlet.java
│       │               │   ├── ReservaTurnoServlet.java
│       │               │   ├── SesionClinicaServlet.java
│       │               │   └── TransaccionController.java
│       │               ├── view
│       │               │   ├── escritorio
│       │               │   │   ├── FrmCalcularRecargoPOS.java
│       │               │   │   ├── FrmConsultarEstadoCuenta.java
│       │               │   │   ├── FrmEmitirComprobante.java
│       │               │   │   ├── FrmGenerarReporte.java
│       │               │   │   ├── FrmRegistrarPagoEfectivo.java
│       │               │   │   ├── FrmRegistrarPagoTarjeta.java
│       │               │   │   └── FrmRegistrarTransaccion.java
│       │               │   ├── AdaptadorNotificaciones.java
│       │               │   ├── frmAdjuntarEstudio.java
│       │               │   ├── frmAgendarCita.java
│       │               │   ├── frmCancelarCita.java
│       │               │   ├── frmConfirmarCita.java
│       │               │   ├── frmConsultarCatalogoProveedores.java
│       │               │   ├── frmConsultarDisponibilidad.java
│       │               │   ├── frmConsultarEspecialista.java
│       │               │   ├── frmConsultarHistoriaClinica.java
│       │               │   ├── frmConsultarHorarios.java
│       │               │   ├── frmConsultarPresupuesto.java
│       │               │   ├── frmConsultarSaldo.java
│       │               │   ├── frmConsultarStock.java
│       │               │   ├── frmDevolverInsumosDefectuosos.java
│       │               │   ├── frmEmitirComprobante.java
│       │               │   ├── frmGenerarOrdenAdelanto.java
│       │               │   ├── frmGenerarOrdenCompra.java
│       │               │   ├── frmGenerarReporte.java
│       │               │   ├── frmGestionarDisponibilidadSemanal.java
│       │               │   ├── frmGestionarHistoriaClinica.java
│       │               │   ├── frmMenuPrincipal.java
│       │               │   ├── frmModificarHorario.java
│       │               │   ├── frmMostrarConfirmacion.java
│       │               │   ├── frmMostrarHistoriaClinica.java
│       │               │   ├── frmMostrarHorariosAlternativos.java
│       │               │   ├── frmProcesarPagoTarjeta.java
│       │               │   ├── frmRegistrarAceptacionPlan.java
│       │               │   ├── frmRegistrarAsistencia.java
│       │               │   ├── frmRegistrarAvanceTratamiento.java
│       │               │   ├── frmRegistrarCita.java
│       │               │   ├── frmRegistrarComprobantePago.java
│       │               │   ├── frmRegistrarDerivacion.java
│       │               │   ├── frmRegistrarEstudioRadiografico.java
│       │               │   ├── frmRegistrarEvaluacion.java
│       │               │   ├── frmRegistrarOdontograma.java
│       │               │   ├── frmRegistrarPago.java
│       │               │   ├── frmRegistrarPlanTratamiento.java
│       │               │   ├── frmRegistrarRecepcionInsumos.java
│       │               │   ├── frmRegistrarRequerimiento.java
│       │               │   ├── frmRegistrarSesionClinica.java
│       │               │   ├── frmRegistrarTrasladoInsumos.java
│       │               │   ├── frmReprogramarCita.java
│       │               │   ├── frmReprogramarCitas.java
│       │               │   └── RegistrarAsistencia.java
│       │               └── web
│       │                   └── VistasHttp.java
│       ├── resources
│       │   └── pe
│       │       └── com
│       │           └── smylive
│       │               └── web
│       │                   └── vistas.tsv
│       └── webapp
│           ├── assets
│           │   ├── portal.css
│           │   ├── portal.js
│           │   ├── prototipo-derivacion.png
│           │   ├── smylive.css
│           │   └── smylive.js
│           ├── META-INF
│           │   └── context.xml
│           ├── WEB-INF
│           │   ├── vistas
│           │   │   ├── comun.jspf
│           │   │   ├── consulta-portal.jspf
│           │   │   ├── dashboard.jspf
│           │   │   ├── portal-datos.jspf
│           │   │   ├── portal-fin.jspf
│           │   │   └── portal.jspf
│           │   └── web.xml
│           ├── adjuntarEstudioRadiografico.jsp
│           ├── agendarCita.jsp
│           ├── aperturarHistoriaClinica.jsp
│           ├── cancelarCita.jsp
│           ├── confirmarCita.jsp
│           ├── consultaPortal.jsp
│           ├── consultarDisponibilidad.jsp
│           ├── consultarEspecialistas.jsp
│           ├── consultarHistoriaClinica.jsp
│           ├── consultarHorarios.jsp
│           ├── consultarPresupuesto.jsp
│           ├── consultarSaldo.jsp
│           ├── consultarStock.jsp
│           ├── devolverInsumosDefectuosos.jsp
│           ├── emitirComprobante.jsp
│           ├── generarOrdenAdelanto.jsp
│           ├── generarOrdenCompra.jsp
│           ├── generarReporte.jsp
│           ├── gestionarDisponibilidadSemanal.jsp
│           ├── index.html
│           ├── index.jsp
│           ├── menu.jsp
│           ├── modificarHorario.jsp
│           ├── mostrarHistoriaClinica.jsp
│           ├── mostrarHorariosAlternativos.jsp
│           ├── procesarPagoTarjeta.jsp
│           ├── registrarAceptacionPlan.jsp
│           ├── registrarAsistencia.jsp
│           ├── registrarAvanceTratamiento.jsp
│           ├── registrarCita.jsp
│           ├── registrarComprobantePago.jsp
│           ├── registrarDerivacion.jsp
│           ├── registrarEstudioRadiografico.jsp
│           ├── registrarEvaluacionEspecialista.jsp
│           ├── registrarOdontograma.jsp
│           ├── registrarPago.jsp
│           ├── registrarPlanTratamiento.jsp
│           ├── registrarRecepcionInsumos.jsp
│           ├── registrarRequerimiento.jsp
│           ├── registrarSesionClinica.jsp
│           ├── reprogramarCita.jsp
│           └── reprogramarCitas.jsp
├── ARBOL.md
├── MATRIZ-VISTAS.md
├── nb-configuration.xml
├── pom.xml
└── README.md
```
