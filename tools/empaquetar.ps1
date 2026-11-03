$ErrorActionPreference='Stop'
$project=Split-Path $PSScriptRoot -Parent
$dist=Join-Path $project 'dist'
New-Item -ItemType Directory -Force -Path $dist|Out-Null
Copy-Item -LiteralPath (Join-Path $project 'target\smylive.war') -Destination (Join-Path $dist 'smylive.war') -Force
$archive=Join-Path (Split-Path $project -Parent) 'SmyLiveWeb-NetBeans-SQLServer.zip'
$names=@('src','tools','database','docs','dist','README.md','pom.xml','nbactions.xml','.gitignore','compilar.ps1','iniciar.ps1','detener.ps1','configurar-sqlserver.ps1','INICIAR-SMYLIVE.cmd')
$paths=$names|ForEach-Object{Join-Path $project $_}
Compress-Archive -LiteralPath $paths -DestinationPath $archive -Force
$zip=[IO.Compression.ZipFile]::OpenRead($archive)
try{
    if($zip.Entries.FullName -match '(^|/|\\)runtime(/|\\)'){throw 'El ZIP incluye datos de ejecución por error.'}
    Write-Host "Paquete verificado: $archive"
    Write-Host "Archivos: $($zip.Entries.Count)"
}finally{$zip.Dispose()}
