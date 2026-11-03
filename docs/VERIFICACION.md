# Verificación de SMYLIVE

Fecha: 3 de noviembre de 2026, zona America/Lima.

## Pruebas automatizadas

**9 pruebas JUnit correctas, sin fallos:** ocho pruebas aisladas de reglas de negocio y una prueba de integración contra Microsoft SQL Server real.

Cubren reserva concurrente de un turno, cruces de citas del paciente, liberación al reprogramar/cancelar, horarios solapados, bloqueo de turnos ocupados, asistencia futura, pagos concurrentes, límites de saldo, referencias de operación, recepción única de compras, consumo de stock, contraseñas y permisos por rol.

La prueba de SQL Server crea sus propios pacientes, profesionales, planes, compras e insumos ficticios; realiza las operaciones de negocio y elimina sus filas al terminar. Confirma el producto de base de datos mediante JDBC. No utiliza H2 como sustituto de SQL Server.

Para repetir las pruebas de integración desde PowerShell en este equipo:

```powershell
$env:SMYLIVE_SQL_INTEGRATION='true'
& 'D:/Apache NetBeans/java/maven/bin/mvn.cmd' -o test
Remove-Item Env:SMYLIVE_SQL_INTEGRATION
```

En una compilación normal se ejecutan las ocho pruebas aisladas y se omite la integración optativa. Los informes se generan en `target/surefire-reports`.

## Comprobaciones HTTP

`tools/verificar-http.ps1` comprueba **24 resultados**: landing y experiencia locales, CSRF inválido, login, tildes UTF-8, las doce vistas de gestión, expediente individual, recibo, CSV y restricciones del rol asistente. El informe se guarda en `runtime/verificacion-http.json`.

`tools/verificar-formularios.ps1` comprueba **7 resultados**: alta, búsqueda y edición de paciente, evolución con texto escapado, subida multipart de PNG, descarga autenticada y consulta externa. Usa una marca GUID exclusiva para sus datos de prueba y limpia sus registros. Requiere conexión integrada de Windows a SQL Server para la limpieza. El informe se guarda en `runtime/verificacion-formularios.json`.

## Revisión visual

Se revisaron la landing y el panel en el navegador integrado. Se comprobó que la interfaz se adapta al ancho disponible de 685 píxeles, sin desbordamiento horizontal del documento. Las capturas se encuentran en `docs/capturas`.

Se verificó el proyecto con Maven incluido en NetBeans y su configuración de ejecución local. La captura nativa de la ventana de NetBeans no respondió; la revisión visual y los flujos se comprobaron en el navegador y Tomcat. La guía explica cómo abrir el proyecto Maven desde NetBeans.
