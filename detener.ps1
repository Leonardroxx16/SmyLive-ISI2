$ErrorActionPreference='Stop'
$configPath=Join-Path $PSScriptRoot 'runtime\servidor.json'
if(-not(Test-Path -LiteralPath $configPath)){Write-Host 'No hay una instancia local configurada.';return}
$config=Get-Content -LiteralPath $configPath -Raw|ConvertFrom-Json
$classPath=(Join-Path $config.TomcatHome 'bin\bootstrap.jar')+';'+(Join-Path $config.TomcatHome 'bin\tomcat-juli.jar')
& $config.Java "-Dcatalina.home=$($config.TomcatHome)" "-Dcatalina.base=$($config.Base)" -classpath $classPath org.apache.catalina.startup.Bootstrap stop
if($LASTEXITCODE -ne 0){throw 'No se pudo solicitar el cierre de Tomcat.'}
$pidPath=Join-Path $PSScriptRoot 'runtime\tomcat.pid'
if(Test-Path -LiteralPath $pidPath){Remove-Item -LiteralPath $pidPath}
Write-Host 'Se solicitó el cierre de la instancia local de SMYLIVE.'
