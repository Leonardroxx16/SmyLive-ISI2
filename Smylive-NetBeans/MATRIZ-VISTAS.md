# Smylive · Matriz de prototipos, vistas y controladores

SHA-256 del MDJ: `3931b7079508c5080d374b04396f281f4efe038593142b8164d8e75a95bda9f9`.

Los nombres de pantalla proceden de los 43 marcos de los ocho diagramas de prototipos. La matriz indica el estado de cada vista compartida. El sufijo de estado se usa para navegar dentro de la misma JSP. «Sin atributo» conserva el control visual fuera del contrato del Bean. Las rutas anotadas existían en Java. Sus métodos HTTP respondían 501 y las acciones de negocio carecían de implementación operativa.

## Navegación

`index.jsp` → **Ingresar al Sistema** (ES) / **Enter the System** (EN) → `menu.jsp` (Resumen clínico) → módulo en el sidebar → pestaña o paso. El cajón **Inspector** reúne los 43 estados del modelo. El selector de rol prioriza módulos en la sesión del navegador. Los indicadores, el buscador rápido y los avisos del portal usan datos de demostración.

| Módulo en el menú | Pantallas accesibles |
|---|---:|
| Atención de consultas externas | 6 |
| Gestion de Cita para el paciente | 5 |
| Gestion plan de tratamiento | 6 |
| Gestión de cobranza | 5 |
| Gestion de Compra de Insumos Dentales | 6 |
| Gestion de Historia Clinica | 5 |
| Gestion de Agendar cita | 5 |
| Gestion de horarios | 5 |

## Prototipo, vista, Bean y controlador

Cada fila es accesible desde el flujo de su módulo y el cajón Inspector. Agenda y Citas reúne los dos grupos de citas. La variante se abre con `?vista=estado` en la JSP compartida.

| Caso de uso / pantalla | JSP | Controles, campos y columnas → Bean | Controlador y acción |
|---|---|---|---|
| Atención de consultas externas · Registrar evaluación de especialista externo <br> Marco 1.1 | `registrarEvaluacionEspecialista.jsp` | Paciente → `PacienteBean.idPaciente`<br>Motivo de la evaluación → `DerivacionBean.motivoDerivacion` | `/EvaluacionEspecialistaServlet`<br>Buscar → `/PacienteServlet.buscarPacientePorDni`<br>Elegir especialista → `/EvaluacionEspecialistaServlet.doPost` → `consultarEspecialistas` (vista previa) |
| Atención de consultas externas · Catálogo de especialistas autorizados <br> Marco 1.2 | `consultarEspecialistas.jsp` | Especialidad → `EspecialistaBean.especialidad`<br>Nombre → `EspecialistaBean.nombres+apellidos`<br>Especialidad → `EspecialistaBean.especialidad`<br>Clínica de procedencia → `EspecialistaBean.institucionOrigen`<br>Seleccionar (acción de fila) | `/EspecialistaServlet` |
| Atención de consultas externas · Registrar derivación <br> Marco 1.3 | `registrarDerivacion.jsp` | Paciente → `PacienteBean.nombres+apellidos`<br>Especialista → `EspecialistaBean.nombres+apellidos`<br>Motivo → `DerivacionBean.motivoDerivacion`<br>Teléfono y dirección → sin atributo<br>N° de orden → `DerivacionBean.codigoDerivacion` | `/DerivacionServlet`<br>Continuar con el estudio radiográfico → `registrarEstudioRadiografico` |
| Atención de consultas externas · Registrar / adjuntar estudio radiográfico <br> Marco 1.4 | `registrarEstudioRadiografico.jsp` | Modalidad del estudio → sin atributo<br>Adjuntar archivo del estudio → `EstudioRadiograficoBean.archivoDigital`<br>Fecha de recepción → sin atributo<br>Centro de origen → sin atributo | `/EstudioRadiograficoServlet`<br>Adjuntar estudio → `/EstudioRadiograficoServlet.doPost` |
| Atención de consultas externas · Adjuntar estudio radiográfico (odontóloga) <br> Marco 1.5 | `adjuntarEstudioRadiografico.jsp` | Orden N° → `DerivacionBean.codigoDerivacion`<br>Columna 1 → `EstudioRadiograficoBean.nombreArchivo`<br>Columna 2 → `EstudioRadiograficoBean.tipoEstudio`<br>Ver (acción de fila) | `/EstudioRadiograficoServlet`<br>+ → `registrarEstudioRadiografico`<br>Guardar estudios → `/EstudioRadiograficoServlet.doPost` |
| Atención de consultas externas · Confirmar y registrar derivación <br> Marco 1.6 | `registrarDerivacion.jsp?vista=confirmacion` | (campo sin etiqueta) → `DerivacionBean.idPaciente`<br>(campo sin etiqueta) → `DerivacionBean.idEspecialistaDestino`<br>(campo sin etiqueta) → `DerivacionBean.motivoDerivacion`<br>Paciente → `PacienteBean.nombres+apellidos`<br>Especialista → `EspecialistaBean.nombres+apellidos`<br>Motivo → `DerivacionBean.motivoDerivacion`<br>Estudio radiográfico → sin atributo | `/DerivacionServlet`<br>Confirmar → `/DerivacionServlet.doPost`<br>Cancelar → `registrarDerivacion` |
| Gestion de Cita para el paciente · Consultar disponibilidad de horarios <br> Marco 2.1 | `consultarHorarios.jsp` | Especialista → `ReservaTurnoBean.idPersonalMedico`<br>Procedimiento → `DetallePlanTratamientoBean.idProcedimiento`<br>Fecha → `ReservaTurnoBean.fechaTurno`<br>Bloques → `ReservaTurnoBean.idReserva` | `/ReservaTurnoServlet`<br>Consultar disponibilidad → `/ReservaTurnoServlet.consultarHorariosDisponibles`<br>Registrar cita en este bloque → `agendarCita` |
| Gestion de Cita para el paciente · Registrar cita dental <br> Marco 2.2 | `agendarCita.jsp` | Bloque → `CitaBean.fechaCita+horaCita`<br>Paciente → `CitaBean.idPaciente`<br>Tipo de cita → sin atributo | `/CitaServlet`<br>Buscar → `/PacienteServlet.buscarPacientePorDni`<br>Guardar cita → `/CitaServlet.agendarCita` |
| Gestion de Cita para el paciente · Confirmación y recordatorio de cita <br> Marco 2.3 | `confirmarCita.jsp` | Paciente → `PacienteBean.nombres+apellidos`<br>Hora → `CitaBean.horaCita`<br>Estado → `CitaBean.estadoCita`<br>Registrar respuesta del paciente → `CitaBean.estadoCita` | `/CitaServlet`<br>Guardar respuesta → `/CitaServlet.confirmarCita`<br>Reenviar mensaje → `/RecordatorioServlet.enviarRecordatorio` |
| Gestion de Cita para el paciente · Registrar asistencia o inasistencia <br> Marco 2.4 | `registrarAsistencia.jsp` | (campo sin etiqueta) → `CitaBean.fechaCita+horaCita`<br>Asistencia → `CitaBean.estadoCita`<br>Estado resultante → `CitaBean.estadoCita` | `/CitaServlet`<br>Reenviar pendientes → `/RecordatorioServlet.enviarRecordatorio`<br>Guardar asistencia → `/CitaServlet.registrarAsistencia` |
| Gestion de Cita para el paciente · Reprogramar o cancelar cita <br> Marco 2.5 | `reprogramarCita.jsp` | Cita actual → `CitaBean.fechaCita+horaCita`<br>Nuevo bloque → `CitaBean.idHorario` | `/CitaServlet`<br>Ver disponibilidad → `consultarHorarios`<br>Reprogramar → `/CitaServlet.reprogramarCita`<br>Cancelar cita → `/CitaServlet.cancelarCita` |
| Gestion plan de tratamiento · Diagnosticar caso clínico y odontograma inicial <br> Marco 3.1 | `registrarOdontograma.jsp` | (campo sin etiqueta) → `PacienteBean.nombres+apellidos`<br>Diagnóstico clínico → `PlanTratamientoBean.diagnosticoCasoClinico`<br>Odontograma (dos arcadas); casillas → `DetallePlanTratamientoBean.piezaDental`<br>Pieza → `DetallePlanTratamientoBean.piezaDental`<br>Condición o procedimiento previsto → `OdontogramaBean.hallazgosDentales` | `/OdontogramaServlet`<br>Guardar diagnóstico → `/OdontogramaServlet.registrarOdontogramaInicial` |
| Gestion plan de tratamiento · Decisión del plan y orden de adelanto <br> Marco 3.2 | `registrarAceptacionPlan.jsp` | Paciente → `PacienteBean.nombres+apellidos`<br>Total del plan → `PlanTratamientoBean.costoTotal`<br>Estado → `PlanTratamientoBean.estadoPlan`<br>Decisión del paciente → `PlanTratamientoBean.estadoPlan`<br>Adelanto (50%) → `OrdenPagoAdelantoBean.montoAdelanto` | `/PlanTratamientoServlet`<br>Registrar decisión → `/PlanTratamientoServlet.registrarAceptacionPlan`<br>Generar orden de pago → `/OrdenPagoAdelantoServlet.generarOrdenAdelanto` |
| Gestion plan de tratamiento · Elaborar plan de tratamiento <br> Marco 3.3 | `registrarPlanTratamiento.jsp` | (campo sin etiqueta) → `PacienteBean.nombres+apellidos`<br>Pieza → `DetallePlanTratamientoBean.piezaDental`<br>Tratamiento → `DetallePlanTratamientoBean.nombreProcedimiento`<br>Cantidad → sin atributo<br>Sesiones o controles previstos → `DetallePlanTratamientoBean.numeroSesionesEstimadas`<br>Observaciones → sin atributo<br>Tipo de aparatología → sin atributo<br>Objetivos → sin atributo<br>Fase → sin atributo<br>Descripción → sin atributo<br>Duración est. → sin atributo<br>Requiere laboratorio o aditamentos especiales → `PlanTratamientoBean.requiereLaboratorioAditamento` | `/PlanTratamientoServlet`<br>+ (acción de interfaz)<br>Continuar al presupuesto → `/PlanTratamientoServlet.registrarPlanTratamiento` → `consultarPresupuesto` (vista previa) |
| Gestion plan de tratamiento · Avance de sesión o control <br> Marco 3.4 | `registrarAvanceTratamiento.jsp` | Sesión o control N° → `DetallePlanTratamientoBean.sesionesEjecutadas`<br>Fecha → `SesionClinicaBean.fechaSesion`<br>Procedimientos realizados → `SesionClinicaBean.procedimiento`<br>Observaciones → sin atributo<br>Odontograma (dos arcadas); casillas → `SesionClinicaBean.piezaDental`<br>Última sesión: finalizar tratamiento → sin atributo | `/PlanTratamientoServlet`<br>+ (acción de interfaz)<br>Guardar avance → `/PlanTratamientoServlet.registrarAvanceTratamiento` |
| Gestion plan de tratamiento · Presupuesto, laboratorio y registro en historia clínica <br> Marco 3.5 | `consultarPresupuesto.jsp` | Pieza → `DetallePlanTratamientoBean.piezaDental`<br>Tratamiento → `DetallePlanTratamientoBean.nombreProcedimiento`<br>Cant. → sin atributo<br>Unitario → `DetallePlanTratamientoBean.costoProcedimiento`<br>Total → sin atributo<br>Total del plan → `PresupuestoBean.costoTotalEstimado`<br>Ajuste por caso → sin atributo<br>Laboratorio → sin atributo<br>Trabajo o aditamento requerido → sin atributo | `/PresupuestoServlet`<br>Registrar orden de laboratorio (sin método web en el modelo)<br>Registrar plan en historia clínica → `/PlanTratamientoServlet.registrarPlanTratamiento` |
| Gestion plan de tratamiento · Finalizar tratamiento y orden de saldo <br> Marco 3.6 | `registrarAvanceTratamiento.jsp?vista=saldo` | (campo sin etiqueta) → `PacienteBean.nombres+apellidos`<br>Sesiones o controles registrados → `DetallePlanTratamientoBean.sesionesEjecutadas`<br>Estado → `PlanTratamientoBean.estadoPlan`<br>Total del plan → `PlanTratamientoBean.costoTotal`<br>Adelanto pagado → sin atributo<br>Saldo pendiente → `EstadoCuentaBean.saldoPendiente` | `/PlanTratamientoServlet`<br>Finalizar tratamiento y generar orden de saldo → `/PlanTratamientoServlet.cambiarEstadoPlan` |
| Gestión de cobranza · Estado de cuenta y saldo pendiente <br> Marco 4.1 | `consultarSaldo.jsp` | Paciente → `EstadoCuentaBean.idPaciente`<br>Total tratamiento → `EstadoCuentaBean.totalTratamiento`<br>Pagado → `EstadoCuentaBean.totalPagado`<br>Saldo pendiente → `EstadoCuentaBean.saldoPendiente`<br>Orden → `OrdenPagoAdelantoBean.codigoOrden`<br>Concepto → `OrdenPagoAdelantoBean.concepto`<br>Monto → `OrdenPagoAdelantoBean.montoAdelanto` | `/PagoServlet`<br>Buscar → `/PagoServlet.doGet`<br>Cobrar orden seleccionada → `registrarPago` |
| Gestión de cobranza · Registrar pago de tratamiento <br> Marco 4.2 | `registrarPago.jsp` | (campo sin etiqueta) → `OrdenPagoAdelantoBean.codigoOrden+concepto`<br>Monto a cobrar → `PagoBean.monto`<br>Método de pago → `PagoBean.metodoPago` | `/PagoServlet`<br>Registrar pago → `/PagoServlet.doPost` |
| Gestión de cobranza · Comprobante de pago electrónico <br> Marco 4.3 | `emitirComprobante.jsp` | Tipo de comprobante → `ComprobanteBean.tipo`<br>RUC o DNI → sin atributo<br>Nombre o razón social → sin atributo<br>Monto → `ComprobanteBean.total` | `/ComprobanteServlet`<br>Emitir comprobante → `/ComprobanteServlet.doPost` |
| Gestión de cobranza · Cuadre de caja diario <br> Marco 4.4 | `generarReporte.jsp` | Fecha → `PagoBean.fechaPago`<br>Sede → sin atributo<br>Método de pago → `PagoBean.metodoPago`<br>Total → `PagoBean.monto` | `/PagoServlet`<br>Cerrar caja → `/PagoServlet.doPost` |
| Gestión de cobranza · Pago con tarjeta POS <br> Marco 4.5 | `procesarPagoTarjeta.jsp` | Monto → `PagoBean.monto`<br>Recargo por comisión bancaria → `RecargoBean.porcentaje+montoRecargo`<br>Total a cobrar → `RecargoBean.totalConRecargo`<br>Estado del POS → sin atributo | `/PagoServlet`<br>Enviar al POS → `/PagoServlet.doPost`<br>Reintentar → `/PagoServlet.doPost`<br>Elegir otro método → `registrarPago` |
| Gestion de Compra de Insumos Dentales · Reporte de stock crítico <br> Marco 5.1 | `consultarStock.jsp` | Sede → `InsumoBean.idSede`<br>Insumo → `InsumoBean.nombre`<br>Stock → `InsumoBean.stockActual`<br>Mínimo → `InsumoBean.stockMinimo` | `/InsumoServlet`<br>Registrar requerimiento → `registrarRequerimiento` |
| Gestion de Compra de Insumos Dentales · Recepción e ingreso al inventario <br> Marco 5.2 | `registrarRecepcionInsumos.jsp` | Orden N° → `OrdenCompraBean.codigo`<br>Insumo → sin atributo<br>Pedido → sin atributo<br>Recibido → `RecepcionBean.cantidadRecibida` | `/RecepcionServlet`<br>Ingresar al inventario → `/RecepcionServlet.doPost` |
| Gestion de Compra de Insumos Dentales · Requerimiento de reabastecimiento <br> Marco 5.3 | `registrarRequerimiento.jsp` | Acción de fila → sin atributo<br>Insumo → `RequerimientoBean.idInsumo`<br>Cantidad → `RequerimientoBean.cantidadSolicitada` | `/InsumoServlet`<br>+ (acción de interfaz)<br>Registrar requerimiento → `/InsumoServlet.doPost` |
| Gestion de Compra de Insumos Dentales · Devolución de insumos defectuosos <br> Marco 5.4 | `devolverInsumosDefectuosos.jsp` | Orden N° → `OrdenCompraBean.codigo`<br>Insumo → `DevolucionBean.idInsumo`<br>Cantidad defectuosa → `DevolucionBean.cantidad` | `/InsumoServlet`<br>Registrar devolución → `/InsumoServlet.doPost` |
| Gestion de Compra de Insumos Dentales · Orden de compra a proveedor <br> Marco 5.5 | `generarOrdenCompra.jsp` | Proveedor (catálogo de autorizados) → `OrdenCompraBean.idProveedor`<br>Insumo → `InsumoBean.nombre`<br>Cantidad → `RequerimientoBean.cantidadSolicitada`<br>Envío de la orden → sin atributo | `/OrdenCompraServlet`<br>Generar y enviar orden → `/OrdenCompraServlet.doPost` |
| Gestion de Compra de Insumos Dentales · Comprobante de pago a proveedor <br> Marco 5.6 | `registrarComprobantePago.jsp` | (campo sin etiqueta) → `OrdenCompraBean.codigo`<br>N° de comprobante → `ComprobantePagoBean.numero`<br>Monto → `ComprobantePagoBean.monto` | `/RecepcionServlet`<br>Registrar comprobante de pago → `/RecepcionServlet.doPost` |
| Gestion de Historia Clinica · Buscar / Consultar historia clínica <br> Marco 6.1 | `consultarHistoriaClinica.jsp` | Nombre o documento del paciente → sin atributo<br>Columna 1 → `HistoriaClinicaBean.nombrePaciente`<br>Columna 2 → `HistoriaClinicaBean.estado` | `/HistoriaClinicaServlet`<br>Buscar → `/HistoriaClinicaServlet.doGet`<br>Aperturar historia → `aperturarHistoriaClinica`<br>Abrir historia clínica → `mostrarHistoriaClinica` |
| Gestion de Historia Clinica · Registrar evolución clínica y odontograma <br> Marco 6.2 | `registrarSesionClinica.jsp` | (campo sin etiqueta) → `PacienteBean.nombres+apellidos`<br>(campo sin etiqueta) → `SesionClinicaBean.fechaSesion`<br>Nota de evolución → `SesionClinicaBean.evolucionClinica`<br>Odontograma (dos arcadas); casillas → `SesionClinicaBean.piezaDental` | `/SesionClinicaServlet`<br>Continuar: adjuntar estudio → `/SesionClinicaServlet.doPost` → `adjuntarEstudioRadiografico#historia` (vista previa) |
| Gestion de Historia Clinica · Historia clínica del paciente <br> Marco 6.3 | `mostrarHistoriaClinica.jsp` | (campo sin etiqueta) → `HistoriaClinicaBean.nombrePaciente`<br>Pestañas Filiación, Antecedentes, Planes, Notas, Estudios, Odontograma<br>Columna 1 → sin atributo<br>Columna 2 → sin atributo | `/HistoriaClinicaServlet`<br>Registrar evolución clínica → `registrarSesionClinica`<br>Imprimir ficha (acción de interfaz) |
| Gestion de Historia Clinica · Adjuntar estudio y guardar <br> Marco 6.4 | `adjuntarEstudioRadiografico.jsp?vista=historia` | Modalidad del estudio → sin atributo<br>Adjuntar estudio radiográfico o diagnóstico → `EstudioRadiograficoBean.nombreArchivo` | `/HistoriaClinicaServlet`<br>Confirmar → `/HistoriaClinicaServlet.doPost`<br>Cancelar → `mostrarHistoriaClinica` |
| Gestion de Historia Clinica · Aperturar historia clínica digital <br> Marco 6.5 | `aperturarHistoriaClinica.jsp` | Nombres y apellidos → `HistoriaClinicaBean.nombrePaciente`<br>Documento de identidad → `HistoriaClinicaBean.dniPaciente`<br>Contacto (teléfono y dirección) → sin atributo<br>Antecedentes médicos → sin atributo | `/HistoriaClinicaServlet`<br>Crear historia clínica → `/HistoriaClinicaServlet.doPost` |
| Gestion de Agendar cita · Calendario de disponibilidad clínica <br> Marco 7.1 | `consultarDisponibilidad.jsp` | Especialista → `HorarioBean.idProfesional`<br>Procedimiento → `DetallePlanTratamientoBean.idProcedimiento`<br>Columna 1 → sin atributo<br>Lun → sin atributo<br>Mar → sin atributo<br>Mié → sin atributo<br>Jue → sin atributo<br>Vie → sin atributo | `/HorarioServlet`<br>Registrar agendamiento en el bloque → `registrarCita` |
| Gestion de Agendar cita · Registrar agendamiento de cita clínica <br> Marco 7.2 | `registrarCita.jsp` | Bloque → `CitaBean.fechaCita+horaCita`<br>Paciente → `CitaBean.idPaciente`<br>Procedimiento → `DetallePlanTratamientoBean.idProcedimiento`<br>Odontóloga responsable → `CitaBean.idProfesional` | `/CitaServlet`<br>Buscar → `/PacienteServlet.buscarPacientePorDni`<br>Registrar agendamiento → `/CitaServlet.agendarCita` → `registrarCita#confirmacion` (vista previa) |
| Gestion de Agendar cita · Agenda del especialista externo <br> Marco 7.3 | `gestionarDisponibilidadSemanal.jsp?vista=externo` | Especialista externo [catálogo] → `EspecialistaBean.idPersonalMedico`<br>Fecha y hora coordinadas → `HorarioBean.fecha`<br>(campo sin etiqueta) → `HorarioBean.horaInicio` | `/HorarioServlet`<br>Registrar agenda del especialista → `/HorarioServlet.doPost` |
| Gestion de Agendar cita · Confirmación del agendamiento <br> Marco 7.4 | `registrarCita.jsp?vista=confirmacion` | (campo sin etiqueta) → `CitaBean.idPaciente`<br>(campo sin etiqueta) → `CitaBean.idProfesional`<br>(campo sin etiqueta) → `DetallePlanTratamientoBean.idProcedimiento`<br>Paciente → `PacienteBean.nombres+apellidos`<br>Fecha y hora → `CitaBean.fechaCita+horaCita`<br>Odontóloga → `ProfesionalBean.nombres`<br>Procedimiento → `DetallePlanTratamientoBean.nombreProcedimiento` | `/CitaServlet`<br>Confirmar → `/CitaServlet.agendarCita`<br>Cancelar → `consultarDisponibilidad` |
| Gestion de Agendar cita · Cruce de horarios detectado <br> Marco 7.5 | `mostrarHorariosAlternativos.jsp` | Bloques → `HorarioBean.idHorario` | `/HorarioServlet`<br>Usar bloque sugerido → `registrarCita`<br>Volver al calendario → `consultarDisponibilidad` |
| Gestion de horarios · Programar agenda de atención <br> Marco 8.1 | `gestionarDisponibilidadSemanal.jsp` | Profesional → `horarios.HorarioBean.idProfesional`<br>Día → sin atributo<br>Inicio → `horarios.HorarioBean.horaInicio`<br>Fin → `horarios.HorarioBean.horaFin`<br>Activo → `ProfesionalBean.activo` | `/HorarioServlet`<br>Guardar disponibilidad → `/HorarioServlet.programarAgenda` |
| Gestion de horarios · Verificación de citas y confirmación <br> Marco 8.2 | `modificarHorario.jsp?vista=confirmacion` | (campo sin etiqueta) → `BloqueoHorarioBean.motivo`<br>(campo sin etiqueta) → `horarios.HorarioBean.horaInicio`<br>(campo sin etiqueta) → `horarios.HorarioBean.horaFin`<br>Paciente → `PacienteBean.nombres+apellidos`<br>Hora → `CitaBean.horaCita` | `/HorarioServlet`<br>Aplicar cambio y notificar → `/HorarioServlet.modificarHorario`<br>Cancelar → `modificarHorario` |
| Gestion de horarios · Matriz general de turnos de la clínica <br> Marco 8.3 | `gestionarDisponibilidadSemanal.jsp?vista=matriz` | Columna 1 → sin atributo<br>Lun → sin atributo<br>Mar → sin atributo<br>Mié → sin atributo<br>Jue → sin atributo<br>Vie → sin atributo | `/HorarioServlet`<br>Modificar o bloquear turnos → `modificarHorario` |
| Gestion de horarios · Reprogramación masiva de citas <br> Marco 8.4 | `reprogramarCitas.jsp` | Paciente → sin atributo<br>Cita original → sin atributo<br>Nuevo bloque → `ReprogramacionBean.idHorarioDestino`<br>Aviso → sin atributo | `/ReprogramacionServlet`<br>Reprogramar y notificar → `/ReprogramacionServlet.confirmarReprogramacionMasiva` |
| Gestion de horarios · Modificar o bloquear turno <br> Marco 8.5 | `modificarHorario.jsp` | Turno seleccionado → `horarios.HorarioBean.fecha+horaInicio+horaFin`<br>(campo sin etiqueta) → sin atributo<br>Motivo → `BloqueoHorarioBean.motivo`<br>Nuevo horario (si modifica) → `horarios.HorarioBean.horaInicio`<br>(campo sin etiqueta) → `horarios.HorarioBean.horaFin` | `/HorarioServlet`<br>Verificar citas del bloque → `/HorarioServlet.modificarHorario` → `modificarHorario#confirmacion` (vista previa) |

## Restricciones de enlace

- Los nombres de Bean se conservan en los controles enlazados. Las filas repetidas usan el mismo nombre de parámetro y un solo ID por documento. Los demás controles están asociados a sus etiquetas sin duplicar IDs.
- Los datos de ejemplo provienen del prototipo. Los datos que entregue Java se presentan con getters de los Beans y se escapan al renderizar. Las columnas sin propiedad son datos de referencia visual.
- Los botones de navegación enlazan vistas compartidas y las operaciones de envío usan las rutas del proyecto. Las confirmaciones muestran el estado de la petición. El modelo no define SQL, APIs POS, mensajería ni carga persistente de adjuntos.

- Los estados de ejemplo son ilustrativos. Las acciones del servidor con contrato parcial devuelven HTTP 501 y un aviso dentro de la JSP. Cinco acciones de continuación preparan una vista previa mediante HTTP 200.

## Texto original por marco

### 1.1 · Registrar evaluación de especialista externo

Vista StarUML `AAAAAAGgwZLCo92WY/k=` en Atención de consultas externas.

- Registrar evaluación de especialista externo
- Paciente
- Buscar
- María Torres Quispe
- Motivo de la evaluación
- Motivo indicado por la odontóloga
- Elegir especialista

### 1.2 · Catálogo de especialistas autorizados

Vista StarUML `AAAAAAGgwZLU792b34M=` en Atención de consultas externas.

- Catálogo de especialistas autorizados
- Especialidad
- Todas
- V
- Clínica de procedencia
- Nombre
- Especialidad
- Especialista Ejemplo A
- [—]
- Seleccionar
- Especialista Ejemplo B
- [—]
- Seleccionar

### 1.3 · Registrar derivación

Vista StarUML `AAAAAAGgwZL8W92gFWs=` en Atención de consultas externas.

- Registrar derivación
- Paciente: María Torres Quispe
- Especialista: Especialista Ejemplo A
- Motivo: El que se registro en la pantalla 1
- Teléfono y dirección
- N° de orden: El que se genera al registrar
- Continuar con el estudio radiográfico

### 1.4 · Registrar / adjuntar estudio radiográfico

Vista StarUML `AAAAAAGgwZMsEd2mL+g=` en Atención de consultas externas.

- Registrar / adjuntar estudio radiográfico
- Modalidad del estudio
- Digital (recibida por correo)
- Física (traída por el paciente)
- ↑
- Adjuntar archivo del estudio
- Solo si la modalidad es física
- Fecha de recepción: [dd/mm/aaaa]
- Centro de origen: [Centro externo]
- Adjuntar estudio

### 1.5 · Adjuntar estudio radiográfico (odontóloga)

Vista StarUML `AAAAAAGgwZNBAN2r+n0=` en Atención de consultas externas.

- Adjuntar estudio radiográfico (odontóloga)
- Orden N° [auto] · María Torres Quispe
- María Torres
- Estudios asociados a la orden
- +
- estudio_ejemplo.jpg · Digital
- Ver
- Visible para: odontóloga y especialista externo
- Guardar estudios

### 1.6 · Confirmar y registrar derivación

Vista StarUML `AAAAAAGgwZNZVt2wqsA=` en Atención de consultas externas.

- Confirmar y registrar derivación
- Paciente: María Torres Quispe / Especialista: Especialista Ejemplo A / Motivo: [—] / Estudio radiográfico: 1 adjunto / Datos de contacto: omitidos
- ¿Confirmar el registro de la derivación?
- Confirmar
- Cancelar
- Derivación registrada · Orden N° [auto]

### 2.1 · Consultar disponibilidad de horarios

Vista StarUML `AAAAAAGgwnwwn8cDljE=` en Gestion de Cita para el paciente.

- Consultar disponibilidad de horarios
- Especialista
- Procedimiento
- [Odontóloga]
- V
- [Seleccionar]
- V
- Fecha
- [dd/mm/aaaa]
- Consultar disponibilidad
- Bloques disponibles
- 09:00
- 10:30
- 11:30
- 15:00
- Registrar cita en este bloque

### 2.2 · Registrar cita dental

Vista StarUML `AAAAAAGgwnxPN8cIQ5w=` en Gestion de Cita para el paciente.

- Registrar cita dental
- Bloque: [fecha] · 10:30 · Odontóloga
- Paciente
- María Torres Quispe
- Buscar
- Tipo de cita
- Seleccionar
- V
- Guardar cita
- Cita registrada · Estado: Programada

### 2.3 · Confirmación y recordatorio de cita

Vista StarUML `AAAAAAGgwnyOI8cOBxw=` en Gestion de Cita para el paciente.

- Confirmación y recordatorio de cita
- Paciente
- Hora
- Estado
- María Torres
- 10:30 am
- Confirmado
- Jorge Peña
- 3:00 pm
- Sin respuesta
- Registrar respuesta del paciente
- Confirmó
- Sin respuesta
- Guardar respuesta
- Reenviar mensaje

### 2.4 · Registrar asistencia o inasistencia

Vista StarUML `AAAAAAGgwn0FL8cX1Xk=` en Gestion de Cita para el paciente.

- Registrar asistencia o inasistencia
- María Torres Quispe · [fecha] · 10:30
- Asistió
- No asistió
- Estado resultante: Atendida / No asistió
- Reenviar pendientes
- Guardar asistencia

### 2.5 · Reprogramar o cancelar cita

Vista StarUML `AAAAAAGgxIkA7/hu2x4=` en Gestion de Cita para el paciente.

- Reprogramar o cancelar cita
- Cita actual: María Torres Quispe · [fecha] · 10:30
- Nuevo bloque
- [Seleccionar bloque disponible]
- Ver disponibilidad
- Reprogramar
- Cancelar cita

### 3.1 · Diagnosticar caso clínico y odontograma inicial

Vista StarUML `AAAAAAGgxHSM3fYPMmQ=` en Gestion plan de tratamiento.

- Diagnosticar caso clínico y odontograma inicial
- María Torres Quispe
- Diagnóstico clínico
- [Diagnóstico registrado por la odontóloga]
- Odontograma inicial
- +
- Arcada superior
- Arcada inferior
- Pieza: [seleccionada]
- Condición o procedimiento previsto: [—]
- Guardar diagnóstico

### 3.2 · Decisión del plan y orden de adelanto

Vista StarUML `AAAAAAGgxHSkE/YUaeM=` en Gestion plan de tratamiento.

- Decisión del plan y orden de adelanto
- Paciente: María Torres Quispe / Total del plan: S/ --- / Estado: Propuesto
- Decisión del paciente
- Aceptado
- Rechazado
- Registrar decisión
- Orden de pago por adelanto (solo si el plan requiere laboratorio o aditamentos)
- Adelanto (50%): S/ ---
- Generar orden de pago

### 3.3 · Elaborar plan de tratamiento

Vista StarUML `AAAAAAGgxHUNFvYebwc=` en Gestion plan de tratamiento.

- Elaborar plan de tratamiento
- María Torres Quispe
- Tratamientos del plan
- +
- Pieza
- Tratamiento
- Cantidad
- [Pieza]
- Curación
- V
- 1
- [Pieza]
- Extracción
- V
- 1
- [Pieza]
- Ortodoncia con brackets
- V
- 1
- Sesiones o controles previstos: [—]
- Observaciones: [—]
- Solo para ortodoncia con brackets
- Tipo de aparatología
- V
- Objetivos: [—]
- Fases previstas
- Fase
- Descripción
- Duración est.
- Fase 1
- [—]
- [—]
- X
- Requiere laboratorio o aditamentos especiales
- Continuar al presupuesto

### 3.4 · Avance de sesión o control

Vista StarUML `AAAAAAGgxHVA3fYlCNg=` en Gestion plan de tratamiento.

- Avance de sesión o control
- +
- Sesión o control N°: [—]
- Fecha: [dd/mm/aaaa]
- Procedimientos realizados
- [Registrados por la odontóloga]
- Observaciones: [—]
- Odontograma de evolución
- Última sesión: finalizar tratamiento
- Guardar avance

### 3.5 · Presupuesto, laboratorio y registro en historia clínica

Vista StarUML `AAAAAAGgxHV3N/Ys+UE=` en Gestion plan de tratamiento.

- Presupuesto, laboratorio y registro en historia clínica
- Pieza
- Tratamiento
- Cant.
- Unitario
- Total
- [Pieza]
- Curación
- 1
- S/ ---
- S/ ---
- [Pieza]
- Extracción
- 1
- S/ ---
- S/ ---
- [Pieza]
- Ortodoncia con brackets
- 1
- S/ ---
- S/ ---
- Total del plan: S/ ---
- Ajuste por caso: S/ ---
- Orden de trabajo de laboratorio dental
- Laboratorio
- Trabajo o aditamento requerido: [—]
- Registrar orden de laboratorio
- Registrar plan en historia clínica

### 3.6 · Finalizar tratamiento y orden de saldo

Vista StarUML `AAAAAAGgxHWcZPYx6eo=` en Gestion plan de tratamiento.

- Finalizar tratamiento y orden de saldo
- María Torres Quispe
- Sesiones o controles registrados: [N°] / Estado: En curso
- Total del plan: S/ --- / Adelanto pagado: S/ --- / Saldo pendiente: S/ ---
- Finalizar tratamiento y generar orden de saldo
- Registra el cierre del plan en la historia clínica.

### 4.1 · Estado de cuenta y saldo pendiente

Vista StarUML `AAAAAAGgxItFZfjBppU=` en Gestión de cobranza.

- Estado de cuenta y saldo pendiente
- María Torres Quispe
- Buscar
- Total tratamiento: S/ 2,800 / Pagado: S/ 1,400
- Saldo pendiente: S/ 1,400
- Órdenes de pago por cobrar
- Orden
- Concepto
- Monto
- Orden 1
- Adelanto
- S/ 1,400
- Pago atrasado: más de 5 días sin comunicación
- Cobrar orden seleccionada

### 4.2 · Registrar pago de tratamiento

Vista StarUML `AAAAAAGgxItbf/jGW64=` en Gestión de cobranza.

- Registrar pago de tratamiento
- Orden 1 Adelanto
- Monto a cobrar: S/ 1,400
- Método de pago
- [Yape / Plin / Transferencia / Tarjeta POS]
- Registrar pago

### 4.3 · Comprobante de pago electrónico

Vista StarUML `AAAAAAGgxItxbPjLabw=` en Gestión de cobranza.

- Comprobante de pago electrónico
- Factura electrónica (cliente con RUC)
- Boleta de venta electrónica (cliente con DNI)
- RUC o DNI: 77859612
- Nombre o razón social: [—]
- Monto: S/ 1,400
- Emitir comprobante

### 4.4 · Cuadre de caja diario

Vista StarUML `AAAAAAGgxIugi/jRifg=` en Gestión de cobranza.

- Cuadre de caja diario
- Fecha: [dd/mm/aaaa]
- Sede: [—]
- Método de pago
- Total
- S/ ---
- Yape / Plin
- S/ ---
- Transferencia
- Tarjeta POS
- S/ ---
- Total del día
- S/ ---
- Cerrar caja

### 4.5 · Pago con tarjeta POS

Vista StarUML `AAAAAAGgxIu96PjWuEU=` en Gestión de cobranza.

- Pago con tarjeta POS
- Monto: S/ 1,400 / Recargo por comisión bancaria: 3% (S/ 42) / Total a cobrar: S/ 1,442
- Estado del POS: esperando respuesta
- V
- Enviar al POS
- Pago rechazado por el POS. Reintente o elija otro método.
- Reintentar
- Elegir otro método

### 5.1 · Reporte de stock crítico

Vista StarUML `AAAAAAGgxMRxvfqq498=` en Gestion de Compra de Insumos Dentales.

- Reporte de stock crítico
- Sede: [—]
- Stock
- Mínimo
- Insumo
- [n]
- [n]
- Insumo Ejemplo A
- [n]
- [n]
- Insumo Ejemplo B
- Insumos con stock en el nivel mínimo o por debajo
- Registrar requerimiento

### 5.2 · Recepción e ingreso al inventario

Vista StarUML `AAAAAAGgxMR+3vqvhEk=` en Gestion de Compra de Insumos Dentales.

- Recepción e ingreso al inventario
- Orden N° [auto] · Proveedor Ejemplo
- Pedido
- Recibido
- Insumo
- [—]
- [—]
- Insumo Ejemplo A
- [—]
- [—]
- Insumo Ejemplo B
- Ingresar al inventario
- Stock actualizado

### 5.3 · Requerimiento de reabastecimiento

Vista StarUML `AAAAAAGgxMTLSvraAOQ=` en Gestion de Compra de Insumos Dentales.

- Requerimiento de reabastecimiento
- Insumos a reabastecer
- +
- Insumo
- Cantidad
- X
- Insumo Ejemplo A
- [—]
- X
- Insumo Ejemplo B
- [—]
- Registrar requerimiento

### 5.4 · Devolución de insumos defectuosos

Vista StarUML `AAAAAAGgxMT13frf03I=` en Gestion de Compra de Insumos Dentales.

- Devolución de insumos defectuosos
- Orden N° [auto] · Proveedor Ejemplo
- Insumo: [Seleccionar]
- V
- Cantidad defectuosa: [—]
- Registrar devolución
- El sistema descuenta lo devuelto del ingreso.

### 5.5 · Orden de compra a proveedor

Vista StarUML `AAAAAAGgxMURBvrkd5U=` en Gestion de Compra de Insumos Dentales.

- Orden de compra a proveedor
- Proveedor (catálogo de autorizados)
- [Proveedor Ejemplo]
- V
- Insumo
- Cantidad
- Insumo Ejemplo A
- [—]
- Insumo Ejemplo B
- [—]
- Envío de la orden: [medio por definir]
- Generar y enviar orden

### 5.6 · Comprobante de pago a proveedor

Vista StarUML `AAAAAAGgxMVAMPrxTcY=` en Gestion de Compra de Insumos Dentales.

- Comprobante de pago a proveedor
- Proveedor Ejemplo · Orden N° [auto]
- N° de comprobante: [—]
- Monto: S/ ---
- Registrar comprobante de pago

### 6.1 · Buscar / Consultar historia clínica

Vista StarUML `AAAAAAGgxNq1U/yTjH8=` en Gestion de Historia Clinica.

- Buscar / Consultar historia clínica
- Nombre o documento del paciente
- Torres
- Buscar
- Coincidencias
- María Torres Quispe
- Historia activa
- [Paciente sin historia]
- Aperturar historia
- Abrir historia clínica

### 6.2 · Registrar evolución clínica y odontograma

Vista StarUML `AAAAAAGgxNrNxfyZ2ro=` en Gestion de Historia Clinica.

- Registrar evolución clínica y odontograma
- María Torres Quispe
- [fecha]
- Nota de evolución
- [Registrada por la odontóloga]
- Odontograma de la sesión
- Continuar: adjuntar estudio

### 6.3 · Historia clínica del paciente

Vista StarUML `AAAAAAGgxNsHdvyfIsk=` en Gestion de Historia Clinica.

- Historia clínica del paciente
- María Torres Quispe
- Filiación
- Antecedentes
- Planes
- Notas
- Estudios
- Odontograma
- [fecha]
- Nota de evolución
- [fecha]
- Plan de tratamiento (Propuesto)
- [fecha]
- Estudio adjunto
- Registrar evolución clínica
- Imprimir ficha

### 6.4 · Adjuntar estudio y guardar

Vista StarUML `AAAAAAGgxNsm/Pykzeo=` en Gestion de Historia Clinica.

- Adjuntar estudio y guardar
- Modalidad del estudio
- Digital
- Física (traída por el paciente)
- ↑
- Adjuntar estudio radiográfico o diagnóstico
- ¿Guardar los cambios en la historia clínica?
- Confirmar
- Cancelar
- Historia clínica actualizada

### 6.5 · Aperturar historia clínica digital

Vista StarUML `AAAAAAGgxNuM9/yrgYE=` en Gestion de Historia Clinica.

- Aperturar historia clínica digital
- Nombres y apellidos: [—]
- Documento de identidad: [—]
- Contacto (teléfono y dirección): [—]
- Antecedentes médicos: [—]
- Crear historia clínica

### 7.1 · Calendario de disponibilidad clínica

Vista StarUML `AAAAAAGgxO/f1v4thbc=` en Gestion de Agendar cita.

- Calendario de disponibilidad clínica
- [Especialista]
- V
- [Procedimiento]
- V
- Lun
- Mar
- Mié
- Jue
- Vie
- 09:00
- Libre
- Ocupado
- Libre
- Libre
- Libre
- 10:30
- Libre
- Libre
- Selecc.
- Ocupado
- Libre
- 12:00
- Ocupado
- Libre
- Libre
- Bloqueado
- Libre
- 15:00
- Libre
- Libre
- Ocupado
- Libre
- Libre
- Registrar agendamiento en el bloque

### 7.2 · Registrar agendamiento de cita clínica

Vista StarUML `AAAAAAGgxO/22P4yfu0=` en Gestion de Agendar cita.

- Registrar agendamiento de cita clínica
- Bloque: Miércoles · 10:30
- Paciente
- María Torres Quispe
- Buscar
- Procedimiento
- [Seleccionar]
- V
- Odontóloga responsable
- [Odontóloga]
- V
- Registrar agendamiento

### 7.3 · Agenda del especialista externo

Vista StarUML `AAAAAAGgxPATX/45mJc=` en Gestion de Agendar cita.

- Agenda del especialista externo
- Especialista externo [catálogo]
- V
- Fecha y hora coordinadas: [—]
- La disponibilidad se coordina caso por caso
- Registrar agenda del especialista

### 7.4 · Confirmación del agendamiento

Vista StarUML `AAAAAAGgxPA2x/4+OK8=` en Gestion de Agendar cita.

- Confirmación del agendamiento
- Paciente: María Torres Quispe / Fecha y hora: Miércoles · 10:30 / Odontóloga: [Odontóloga] / Procedimiento: [—]
- ¿Confirmar el agendamiento?
- Confirmar
- Cancelar
- Cita agendada · Confirmación de cita emitida

### 7.5 · Cruce de horarios detectado

Vista StarUML `AAAAAAGgxPCb2/5HBoE=` en Gestion de Agendar cita.

- Cruce de horarios detectado
- El bloque seleccionado se cruza con otra cita.
- Bloques alternativos sugeridos
- Mié 11:30
- Vie 09:00
- Vie 10:30
- Usar bloque sugerido
- Volver al calendario

### 8.1 · Programar agenda de atención

Vista StarUML `AAAAAAGgxP9nSf+nNJs=` en Gestion de horarios.

- Programar agenda de atención
- Profesional: [Odontóloga]
- V
- Día
- Inicio
- Fin
- Activo
- [hh:mm]
- [hh:mm]
- X
- Lunes
- Martes
- [hh:mm]
- [hh:mm]
- X
- Miércoles
- [hh:mm]
- [hh:mm]
- X
- Jueves
- [hh:mm]
- [hh:mm]
- Guardar disponibilidad

### 8.2 · Verificación de citas y confirmación

Vista StarUML `AAAAAAGgxP+Bv/+tX6c=` en Gestion de horarios.

- Verificación de citas y confirmación
- Citas ya agendadas en el bloque
- Hora
- Paciente
- 10:30
- María Torres
- 11:30
- Jorge Peña
- 2 citas afectadas: se notificará a recepción y a los pacientes.
- Aplicar cambio y notificar
- Cancelar

### 8.3 · Matriz general de turnos de la clínica

Vista StarUML `AAAAAAGgxP+7Rv+2cNQ=` en Gestion de horarios.

- Matriz general de turnos de la clínica
- Lun
- Mar
- Mié
- Jue
- Vie
- 09:00
- Odont.
- Odont.
- Odont.
- —
- Odont.
- 10:30
- Odont.
- Odont.
- Odont.
- —
- Odont.
- 12:00
- Odont.
- —
- Odont.
- —
- —
- Odont. = turno de la odontóloga · — = sin atención
- Modificar o bloquear turnos

### 8.4 · Reprogramación masiva de citas

Vista StarUML `AAAAAAGgxP/6v//AI0E=` en Gestion de horarios.

- Reprogramación masiva de citas
- Paciente
- Cita original
- Nuevo bloque
- Aviso
- María Torres
- Mié 10:30
- [Seleccionar]
- Pendiente
- Jorge Peña
- Mié 11:30
- [Seleccionar]
- Pendiente
- El aviso al paciente se envía por WhatsApp al reprogramar.
- Reprogramar y notificar

### 8.5 · Modificar o bloquear turno

Vista StarUML `AAAAAAGgxQBHk//ILS0=` en Gestion de horarios.

- Modificar o bloquear turno
- Turno seleccionado: Miércoles · 10:30 – 12:00
- Modificar turno
- Bloquear turno
- Motivo
- [Emergencia / Permiso]
- Nuevo horario (si modifica): [hh:mm – hh:mm]
- Verificar citas del bloque
