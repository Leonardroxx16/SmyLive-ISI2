# SMYLIVE Web para Apache NetBeans

Aplicación web académica de gestión de clínica dental, basada en el modelo SMYLIVE trabajado en StarUML y en la landing azul proporcionada. Implementa MVC con Jakarta Servlets, vistas JSP, servicios de negocio y DAO con JDBC. La aplicación guarda sus registros en **SQL Server**.

![Vista general de la aplicación](docs/capturas/panel-vista.png)

## Portal clínico · Fase 4

[Smylive-NetBeans](Smylive-NetBeans/) contiene la landing interactiva, el resumen clínico, el sidebar por módulos y el Inspector con los 43 estados de los prototipos. Para probar esta versión, abre la subcarpeta en NetBeans y sigue su [guía de ejecución](Smylive-NetBeans/README.md). Los indicadores y la búsqueda del portal usan datos de demostración.

## Ejecutar en Windows

Necesitas Windows de 64 bits, JDK 17 o posterior, Tomcat 10.1, SQL Server con TCP habilitado en loopback y `sqlcmd`. Para compilar, usa Maven desde NetBeans o agrega `mvn` al `PATH`.

1. Clona el repositorio y abre una consola de PowerShell en la carpeta que contiene `pom.xml`.
2. Descarga la DLL oficial siguiendo la [guía del controlador JDBC](tools/jdbc/ORIGEN.md).
3. Ejecuta `./configurar-sqlserver.ps1`. Usa `-Puerto` si tu instancia local escucha en un puerto distinto de 1433. La cuenta de Windows debe poder crear la base `SmyLive` y sus tablas.
4. Define `CATALINA_HOME` con la ruta de tu Tomcat antes de abrir NetBeans. En NetBeans selecciona **File → Open Project**, elige la raíz del repositorio y ejecuta el proyecto con **Run** o `F6`.
5. Abre [SMYLIVE local](http://127.0.0.1:8090/smylive/).

También puedes compilar y arrancar desde PowerShell. Cambia la ruta de Tomcat por la de tu equipo.

```powershell
./compilar.ps1 -ConInternet
./iniciar.ps1 -SinCompilar -TomcatHome 'C:\ruta\a\apache-tomcat-10.1'
```

Ejecuta `./detener.ps1` para cerrar la instancia local. Los registros de Tomcat quedan en `runtime/stderr.log` y `runtime/tomcat/logs`. Los adjuntos se guardan en `runtime/data/adjuntos`.

## Cuentas de demostración

Contraseña para las cuatro cuentas: **`SmyLive2026!`**. Los pacientes y profesionales precargados son ficticios.

| Rol | Correo | Acceso |
| --- | --- | --- |
| Administración | `admin@smylive.local` | Todos los módulos |
| Recepción | `recepcion@smylive.local` | Pacientes, citas, horarios, avisos, cobranza y reportes |
| Odontología | `odontologa@smylive.local` | Pacientes, citas, horarios, historias, planes y consultas externas |
| Asistencia dental | `asistente@smylive.local` | Insumos, proveedores y compras |

## Instalación comprobada

| Componente | Instalación utilizada |
| --- | --- |
| Apache NetBeans | 27 |
| Java | Oracle JDK 24.0.2 con compilación para Java 17 |
| Maven | 3.9.11, incluido en NetBeans |
| Apache Tomcat | 10.1.61 |
| Servlets / JSP | Jakarta Servlet 6.0 y Jakarta Pages 3.1 |
| SQL Server | 2022, instancia predeterminada `MSSQLSERVER`, versión 16.0.1210.3 |
| Base | `SmyLive`, 15 tablas, puerto TCP local 1433 |
| Controlador JDBC | Microsoft JDBC 13.6.0.jre11, autenticación integrada de Windows |
| Servidor web local | Tomcat propio, puerto 8090, acceso por loopback |

## Funciones implementadas

- Landing original adaptada al español, con animación y utilidades CSS locales. Funciona sin Tailwind CDN ni fuentes externas. La página principal añade presentación de la clínica y acceso al sistema.
- Inicio y cierre de sesión, contraseñas PBKDF2, permisos comprobados en servidor, CSRF y salida HTML escapada.
- Registro, búsqueda por nombre/DNI y edición de pacientes.
- Disponibilidad por profesional, fecha e intervalo; bloqueo y desbloqueo de turnos.
- Registro y confirmación de citas, reprogramación, cancelación y registro de asistencia o inasistencia.
- Validación de cruces de profesionales y pacientes; reserva y liberación transaccional de turnos.
- Evoluciones clínicas por paciente, antecedentes, diagnóstico, indicaciones y pieza dental en notación FDI.
- Estudios PDF, PNG y JPEG de hasta 5 MB, con descarga protegida por sesión y rol.
- Planes de tratamiento, aceptación/rechazo y cierre, presupuesto y referencia de adelanto del 50%.
- Pagos parciales, saldos, control de sobrepagos, medios de pago y recibos internos imprimibles.
- Inventario, stock mínimo, consumo, proveedores, órdenes de compra y recepción con actualización única del stock.
- Derivaciones a especialistas externos e informes de evaluación.
- Avisos manuales asociados al registro, reprogramación y cambio de estado de citas.
- Reportes de ingresos por periodo, cuentas por cobrar y exportación CSV.

La integración automática con WhatsApp, bancos/POS y SUNAT no está implementada. Las operaciones financieras se registran manualmente y los recibos son internos. La historia registra piezas FDI y evoluciones; no incluye un odontograma gráfico. La reprogramación se realiza por cita. El descuento de la landing es parte del juego y no modifica presupuestos o pagos.

## SQL Server y configuración

`database/01_crear_base.sql` contiene la creación idempotente de la base y las tablas, para abrirlo en SSMS. Las tablas también se comprueban al iniciar la aplicación. Los datos de demostración se cargan solo cuando la tabla de usuarios está vacía.

La conexión está en `runtime/database.properties`. Usa la sesión de Windows y no guarda contraseñas de SQL Server. El script de inicio indica a Java dónde encontrar ese archivo y la biblioteca nativa oficial de Microsoft en `tools/jdbc`.

La opción `-ConfigurarTcpLocal` corresponde a la instancia predeterminada de SQL Server 2022 y requiere una consola de administrador. Habilita TCP en loopback y reinicia el servicio. Comprueba que no haya otras sesiones de trabajo antes de ejecutarla.

La conexión de desarrollo está cifrada con TLS y acepta el certificado local autofirmado mediante `trustServerCertificate=true`. Esa excepción está limitada a la URL de desarrollo en loopback.

Para un despliegue WAR tradicional en otro Tomcat, configura estas opciones de su JVM y copia el archivo de conexión a la ruta indicada:

```text
--enable-native-access=ALL-UNNAMED
-Djava.library.path="RUTA_DEL_PROYECTO/tools/jdbc"
-Dsmylive.db.config="RUTA_DEL_PROYECTO/runtime/database.properties"
-Dsmylive.data.dir="RUTA_DEL_PROYECTO/runtime/data"
-Duser.timezone=America/Lima
```

## Código y modelo

```text
src/main/java/pe/edu/smylive/
  config/       ConexionBD e inicialización de datos
  controller/   Servlets y filtro de autorización/CSRF
  dao/          Contrato DAO y operaciones JDBC parametrizadas
  model/        UsuarioBean y CitaBean
  service/      Reglas transaccionales de citas, cobranza e inventario
  util/         Hash de contraseñas, validación y escape
src/main/resources/database/
  schema-sqlserver.sql   Esquema real de SQL Server
  schema.sql             Esquema H2 solo para pruebas automáticas
src/main/webapp/
  index.html            Entrada pública
  experiencia.html      Landing interactiva adaptada
  assets/               CSS y JavaScript locales
  WEB-INF/views/        Vistas JSP privadas y módulos
src/test/java/          Pruebas unitarias y de integración
database/              SQL para SSMS
docs/                  Alcance, verificación y capturas
tools/                 Adaptadores y comprobaciones reproducibles
target/smylive.war      Aplicación compilada
```

La landing adaptada está incluida en `src/main/webapp/experiencia.html`. `tools/generar-esquema.cjs` regenera el DDL de SQL Server a partir del esquema de pruebas.

## Verificación

Se comprobaron las reglas de negocio, flujos reales sobre SQL Server, las vistas JSP, permisos HTTP y formularios con datos ficticios. Los detalles están en `docs/VERIFICACION.md`.

H2 se utiliza únicamente en las pruebas aisladas. La aplicación se inicia con SQL Server; no cambia silenciosamente a H2 si falta conexión.

Referencias de compatibilidad: [Apache Tomcat 10.1 y Jakarta EE](https://tomcat.apache.org/migration-10.1.html), [propiedades JDBC de Microsoft](https://learn.microsoft.com/sql/connect/jdbc/setting-the-connection-properties).

Para regenerar el paquete de entrega, ejecuta `tools/empaquetar.ps1` después de compilar. Incluye código fuente, SQL, documentación, DLL JDBC firmada y `dist/smylive.war`. Excluye registros, adjuntos y configuración de ejecución.
