$ErrorActionPreference='Stop'
$project=Split-Path $PSScriptRoot -Parent
$status=Join-Path $project 'runtime\configuracion-sql-resultado.json'
try {
    & (Join-Path $project 'configurar-sqlserver.ps1') -ConfigurarTcpLocal
    @{Ok=$true;Mensaje='SQL Server listo para SMYLIVE.'}|ConvertTo-Json|Set-Content -LiteralPath $status -Encoding utf8
}catch{
    @{Ok=$false;Mensaje=$_.Exception.Message}|ConvertTo-Json|Set-Content -LiteralPath $status -Encoding utf8
    exit 1
}
