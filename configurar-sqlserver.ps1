param([string]$Instancia='.',[int]$Puerto=1433,[switch]$ConfigurarTcpLocal)
$ErrorActionPreference='Stop'
$sqlcmd=Get-Command sqlcmd.exe -ErrorAction SilentlyContinue
$sqlcmdPath=if(Test-Path -LiteralPath 'C:\Program Files\Microsoft SQL Server\Client SDK\ODBC\180\Tools\Binn\SQLCMD.EXE'){'C:\Program Files\Microsoft SQL Server\Client SDK\ODBC\180\Tools\Binn\SQLCMD.EXE'}elseif($sqlcmd){$sqlcmd.Source}else{throw 'Instala las herramientas sqlcmd de Microsoft.'}
$runtime=Join-Path $PSScriptRoot 'runtime'
New-Item -ItemType Directory -Force -Path $runtime|Out-Null
if($ConfigurarTcpLocal){
    if($Instancia -ne '.'){throw 'La configuración TCP automática solo se admite para la instancia predeterminada local.'}
    $tcp='HKLM:\SOFTWARE\Microsoft\Microsoft SQL Server\MSSQL16.MSSQLSERVER\MSSQLServer\SuperSocketNetLib\Tcp'
    if(-not(Test-Path -LiteralPath $tcp)){throw 'No se encontró la instancia local SQL Server 2022.'}
    $key=Get-ItemProperty -LiteralPath $tcp
    if($key.Enabled -eq 0){
        # Se verifica que no haya sesiones de trabajo antes de reiniciar esta instancia.
        $active=& $sqlcmdPath -S 'lpc:.' -E -C -l 5 -h -1 -W -Q "SET NOCOUNT ON; SELECT COUNT(*) FROM sys.dm_exec_sessions WHERE is_user_process=1 AND session_id<>@@SPID AND program_name<>'SQLServerCEIP';"
        if($LASTEXITCODE -ne 0){throw 'No se pudo revisar las conexiones activas.'}
        if([int](($active|Where-Object{$_ -match '^\d+$'})|Select-Object -First 1) -gt 0){throw 'Hay otras sesiones en SQL Server. Cierra las conexiones antes de activar TCP local.'}
        $backup=@{Raiz=@{Enabled=$key.Enabled;ListenOnAllIPs=$key.ListenOnAllIPs};IPs=@()}
        foreach($ip in Get-ChildItem -LiteralPath $tcp){$properties=Get-ItemProperty -LiteralPath $ip.PSPath;$backup.IPs+=@{Name=$ip.PSChildName;Enabled=$properties.Enabled;TcpPort=$properties.TcpPort;TcpDynamicPorts=$properties.TcpDynamicPorts;IpAddress=$properties.IpAddress}}
        $backup|ConvertTo-Json -Depth 5|Set-Content -LiteralPath (Join-Path $runtime 'sqlserver-tcp-anterior.json') -Encoding utf8
        Set-ItemProperty -LiteralPath $tcp -Name Enabled -Value 1
        Set-ItemProperty -LiteralPath $tcp -Name ListenOnAllIPs -Value 0
        foreach($ip in Get-ChildItem -LiteralPath $tcp){
            $properties=Get-ItemProperty -LiteralPath $ip.PSPath
            if($ip.PSChildName -ne 'IPAll'){
                $local=$properties.IpAddress -in @('127.0.0.1','::1')
                Set-ItemProperty -LiteralPath $ip.PSPath -Name Enabled -Value ([int]$local)
                if($local){Set-ItemProperty -LiteralPath $ip.PSPath -Name TcpPort -Value "$Puerto";Set-ItemProperty -LiteralPath $ip.PSPath -Name TcpDynamicPorts -Value ''}
            }
        }
        Restart-Service -Name MSSQLSERVER
        (Get-Service -Name MSSQLSERVER).WaitForStatus('Running',[TimeSpan]::FromSeconds(30))
    }
}
& $sqlcmdPath -S "tcp:127.0.0.1,$Puerto" -E -C -l 8 -b -Q "SET NOCOUNT ON; IF DB_ID(N'SmyLive') IS NULL CREATE DATABASE [SmyLive];"
if($LASTEXITCODE -ne 0){throw 'No se pudo crear o abrir la base SmyLive. Revisa la conexión TCP y los permisos de Windows.'}
& $sqlcmdPath -S "tcp:127.0.0.1,$Puerto" -E -C -l 8 -b -d SmyLive -i (Join-Path $PSScriptRoot 'src\main\resources\database\schema-sqlserver.sql') -f 65001
if($LASTEXITCODE -ne 0){throw 'No se pudieron crear las tablas de SMYLIVE.'}
# TLS cifra la conexión. Se acepta el certificado autofirmado solo para esta instancia de desarrollo en loopback.
[IO.File]::WriteAllText((Join-Path $runtime 'database.properties'),"jdbc.url=jdbc:sqlserver://127.0.0.1:$Puerto;databaseName=SmyLive;integratedSecurity=true;encrypt=true;trustServerCertificate=true;loginTimeout=8;sendTimeAsDatetime=false",[Text.UTF8Encoding]::new($false))
Write-Host "SQL Server configurado: base SmyLive en 127.0.0.1:$Puerto, autenticación de Windows."
