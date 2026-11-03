param([switch]$ConInternet)
$ErrorActionPreference='Stop'
Push-Location $PSScriptRoot
try {
    $maven=Get-Command mvn.cmd -ErrorAction SilentlyContinue
    $mavenPath=if($maven){$maven.Source}else{'D:\Apache NetBeans\java\maven\bin\mvn.cmd'}
    if(-not(Test-Path -LiteralPath $mavenPath)){throw 'No se encontró Maven. Ejecuta Clean and Build en NetBeans o agrega Maven al PATH.'}
    $mavenArgs=@('package')
    if(-not $ConInternet){$mavenArgs=@('-o')+$mavenArgs}
    & $mavenPath @mavenArgs
    if($LASTEXITCODE -ne 0){throw 'La compilación falló. Si faltan dependencias, usa .\compilar.ps1 -ConInternet.'}
} finally {Pop-Location}
