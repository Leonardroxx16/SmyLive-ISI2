param([int]$Puerto=8090,[string]$TomcatHome=$env:CATALINA_HOME,[switch]$SinNavegador,[switch]$SinCompilar)
$ErrorActionPreference='Stop'
if (-not $TomcatHome) { $TomcatHome = 'D:\tomcat\apache-tomcat-10.1.61' }
if($Puerto -lt 1024 -or $Puerto -gt 55000){throw 'El puerto debe estar entre 1024 y 55000.'}
if(-not(Test-Path -LiteralPath (Join-Path $TomcatHome 'bin\bootstrap.jar'))){throw "Tomcat no encontrado en $TomcatHome"}
if(-not $SinCompilar){& (Join-Path $PSScriptRoot 'compilar.ps1')}
$runtime=Join-Path $PSScriptRoot 'runtime'
$base=Join-Path $runtime 'tomcat'
$datos=Join-Path $runtime 'data'
if(-not(Test-Path -LiteralPath (Join-Path $runtime 'database.properties'))){throw 'Primero configura SQL Server con .\configurar-sqlserver.ps1.'}
if (-not (Test-Path -LiteralPath (Join-Path $PSScriptRoot 'tools\jdbc\mssql-jdbc_auth-13.6.0.x64.dll'))) {
    throw 'Falta la biblioteca de autenticación de SQL Server. Sigue los pasos de tools\jdbc\ORIGEN.md.'
}
$pidFile=Join-Path $runtime 'tomcat.pid'
if(Test-Path -LiteralPath $pidFile){$serverPid=[int](Get-Content -LiteralPath $pidFile);$existing=Get-Process -Id $serverPid -ErrorAction SilentlyContinue;if($existing -and $existing.ProcessName -eq 'java'){& (Join-Path $PSScriptRoot 'detener.ps1');if(-not $existing.WaitForExit(10000)){throw 'La instancia anterior todavía está cerrándose. Intenta nuevamente.'}}}
$listener=[System.Net.Sockets.TcpListener]::new([System.Net.IPAddress]::Loopback,$Puerto)
try{$listener.Start()}catch{throw "El puerto $Puerto está ocupado. Usa -Puerto 8092."}finally{$listener.Stop()}
foreach($folder in @('conf','logs','temp','webapps','work')){New-Item -ItemType Directory -Force -Path (Join-Path $base $folder)|Out-Null}
New-Item -ItemType Directory -Force -Path $datos|Out-Null
foreach($name in @('catalina.properties','logging.properties','web.xml','context.xml')){Copy-Item -LiteralPath (Join-Path $TomcatHome "conf\$name") -Destination (Join-Path $base "conf\$name") -Force}
$shutdown=[guid]::NewGuid().ToString('N')
$serverXml=@"
<?xml version="1.0" encoding="UTF-8"?>
<Server port="$($Puerto+10000)" address="127.0.0.1" shutdown="$shutdown">
 <Listener className="org.apache.catalina.core.JreMemoryLeakPreventionListener"/>
 <Service name="Catalina"><Connector address="127.0.0.1" port="$Puerto" protocol="HTTP/1.1" connectionTimeout="20000" URIEncoding="UTF-8" maxPostSize="6291456"/>
 <Engine name="Catalina" defaultHost="localhost"><Host name="localhost" appBase="webapps" unpackWARs="true" autoDeploy="false"><Valve className="org.apache.catalina.valves.AccessLogValve" directory="logs" prefix="access" suffix=".log" pattern="%h %l %u %t &quot;%r&quot; %s %b"/></Host></Engine></Service>
</Server>
"@
Set-Content -LiteralPath (Join-Path $base 'conf\server.xml') -Value $serverXml -Encoding utf8
# La copia usa su propia instancia y sus propios datos. No modifica LibreHotel ni la instalación de Tomcat.
$expanded=Join-Path $base 'webapps\smylive'
if(Test-Path -LiteralPath $expanded){
    $resolved=[IO.Path]::GetFullPath($expanded)
    $expected=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot 'runtime\tomcat\webapps\smylive'))
    if($resolved -ne $expected -or -not $resolved.StartsWith([IO.Path]::GetFullPath($PSScriptRoot)+[IO.Path]::DirectorySeparatorChar)){throw 'Ruta de despliegue no válida.'}
    Remove-Item -LiteralPath $resolved -Recurse -Force
}
$compiled=Join-Path $base 'work\Catalina\localhost\smylive'
if(Test-Path -LiteralPath $compiled){
    $resolved=[IO.Path]::GetFullPath($compiled)
    $expected=[IO.Path]::GetFullPath((Join-Path $PSScriptRoot 'runtime\tomcat\work\Catalina\localhost\smylive'))
    if($resolved -ne $expected -or -not $resolved.StartsWith([IO.Path]::GetFullPath($PSScriptRoot)+[IO.Path]::DirectorySeparatorChar)){throw 'Ruta de caché no válida.'}
    Remove-Item -LiteralPath $resolved -Recurse -Force
}
Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'target\smylive.war') -Destination (Join-Path $base 'webapps\smylive.war') -Force
$javaPath = if ($env:JAVA_HOME) { Join-Path $env:JAVA_HOME 'bin\java.exe' }
if (-not $javaPath -or -not (Test-Path -LiteralPath $javaPath)) { $javaPath = (Get-Command java.exe).Source }
$classPath=(Join-Path $TomcatHome 'bin\bootstrap.jar')+';'+(Join-Path $TomcatHome 'bin\tomcat-juli.jar')
$javaArgs=@('--enable-native-access=ALL-UNNAMED',"-Djava.library.path=`"$(Join-Path $PSScriptRoot 'tools\jdbc')`"","-Dcatalina.home=`"$TomcatHome`"","-Dcatalina.base=`"$base`"","-Dsmylive.data.dir=`"$datos`"","-Dsmylive.db.config=`"$(Join-Path $runtime 'database.properties')`"","-Djava.io.tmpdir=`"$(Join-Path $base 'temp')`"",'-Duser.timezone=America/Lima','-Dfile.encoding=UTF-8',"-Djava.util.logging.config.file=`"$(Join-Path $base 'conf\logging.properties')`"",'-Djava.util.logging.manager=org.apache.juli.ClassLoaderLogManager','-classpath',"`"$classPath`"",'org.apache.catalina.startup.Bootstrap','start')
$emptyInput=Join-Path $runtime 'stdin.empty'
[IO.File]::WriteAllText($emptyInput,'')
$proc=Start-Process -FilePath $javaPath -ArgumentList $javaArgs -WorkingDirectory $PSScriptRoot -WindowStyle Hidden -RedirectStandardInput $emptyInput -RedirectStandardOutput (Join-Path $runtime 'stdout.log') -RedirectStandardError (Join-Path $runtime 'stderr.log') -PassThru
Set-Content -LiteralPath $pidFile -Value $proc.Id
@{TomcatHome=$TomcatHome;Base=$base;Puerto=$Puerto;Java=$javaPath;Url="http://localhost:$Puerto/smylive/"}|ConvertTo-Json|Set-Content -LiteralPath (Join-Path $runtime 'servidor.json') -Encoding utf8
$url="http://localhost:$Puerto/smylive/"
$ready=$false
for($i=0;$i -lt 40;$i++){Start-Sleep -Milliseconds 500;try{$response=Invoke-WebRequest -Uri "http://127.0.0.1:$Puerto/smylive/" -UseBasicParsing -TimeoutSec 2;if($response.StatusCode -eq 200){$ready=$true;break}}catch{};if($proc.HasExited){break}}
if(-not $ready){throw "Tomcat no respondió. Revisa $runtime\stderr.log"}
Write-Host "SMYLIVE listo: $url"
if(-not $SinNavegador){Start-Process $url}
