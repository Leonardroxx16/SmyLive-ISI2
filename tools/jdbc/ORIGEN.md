# Biblioteca de autenticación de SQL Server

Descarga la biblioteca de autenticación integrada de Microsoft desde Maven Central. Ejecuta estos comandos desde la raíz del repositorio en Windows de 64 bits.

```powershell
$dll = 'tools/jdbc/mssql-jdbc_auth-13.6.0.x64.dll'
Invoke-WebRequest 'https://repo.maven.apache.org/maven2/com/microsoft/sqlserver/mssql-jdbc_auth/13.6.0.x64/mssql-jdbc_auth-13.6.0.x64.dll' -OutFile $dll
Get-AuthenticodeSignature $dll | Select-Object Status, SignerCertificate
```

Comprueba que el estado sea `Valid` y que el firmante sea Microsoft Corporation. Maven descarga el JAR JDBC declarado en `pom.xml`. Java carga la DLL desde `tools/jdbc` para usar la sesión de Windows.

Documentación oficial:

https://learn.microsoft.com/sql/connect/jdbc/building-the-connection-url

https://learn.microsoft.com/sql/connect/jdbc/setting-the-connection-properties
