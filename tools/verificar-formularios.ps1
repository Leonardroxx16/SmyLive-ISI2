param([string]$BaseUrl='http://127.0.0.1:8090/smylive')
$ErrorActionPreference='Stop'
$marker='PRUEBA-HTTP-'+[guid]::NewGuid().ToString('N')
$sqlcmd='C:\Program Files\Microsoft SQL Server\Client SDK\ODBC\180\Tools\Binn\SQLCMD.EXE'
$patientId=0
$archivo=Join-Path $PSScriptRoot "..\runtime\$marker.png"
function Token($html){return [regex]::Match($html,'name=["'']csrf["''] value=["'']([^"'']+)').Groups[1].Value}
function Check($label,$ok){if(-not $ok){throw "Falló: $label"};Write-Host "OK $label"}
try{
    $login=Invoke-WebRequest "$BaseUrl/login" -SessionVariable auth -UseBasicParsing
    $dashboard=Invoke-WebRequest "$BaseUrl/login" -Method Post -WebSession $auth -Body @{csrf=(Token $login.Content);correo='admin@smylive.local';clave='SmyLive2026!'} -UseBasicParsing
    $token=Token $dashboard.Content
    $dni="$(Get-Random -Minimum 90000000 -Maximum 99999999)"
    $body=@{csrf=$token;accion='guardar';dni=$dni;nombre=$marker;telefono='900000099';correo='prueba@example.test';nacimiento='2000-01-01';direccion='Dirección ficticia de prueba'}
    $create=Invoke-WebRequest "$BaseUrl/app/pacientes" -Method Post -WebSession $auth -Body $body -UseBasicParsing
    Check 'Alta de paciente en SQL Server' ($create.Content.Contains('Registro guardado correctamente.'))
    $lookup=Invoke-WebRequest "$BaseUrl/app/pacientes?q=$marker" -WebSession $auth -UseBasicParsing
    $patientId=[int][regex]::Match($lookup.Content,'editar=(\d+)').Groups[1].Value
    Check 'Búsqueda de paciente guardado' ($patientId -gt 0)
    $body.id=$patientId;$body.direccion='Actualización de prueba'
    $update=Invoke-WebRequest "$BaseUrl/app/pacientes" -Method Post -WebSession $auth -Body $body -UseBasicParsing
    Check 'Edición de paciente' ($update.Content.Contains('Registro guardado correctamente.'))
    $history=Invoke-WebRequest "$BaseUrl/app/historias" -Method Post -WebSession $auth -Body @{csrf=$token;accion='crear';paciente=$patientId;antecedentes='Sin antecedentes (dato ficticio)';diagnostico='Prueba <script> de texto escapado';indicaciones='Registro de prueba';pieza='16'} -UseBasicParsing
    Check 'Historia clínica con texto escapado' ($history.Content.Contains('Registro guardado correctamente.') -and $history.Content.Contains('Prueba &lt;script&gt;'))
    [IO.File]::WriteAllBytes($archivo,[Convert]::FromBase64String('iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAusB9Wl6kToAAAAASUVORK5CYII='))
    $upload=Invoke-WebRequest "$BaseUrl/app/adjuntos" -Method Post -WebSession $auth -Form @{csrf=$token;accion='subir';paciente="$patientId";archivo=(Get-Item -LiteralPath $archivo)} -UseBasicParsing
    Check 'Subida multipart de estudio PNG' ($upload.Content.Contains('Registro guardado correctamente.') -and $upload.Content.Contains("$marker.png"))
    $adjunto=[int][regex]::Match($upload.Content,'/app/adjuntos\?id=(\d+)').Groups[1].Value
    $download=Invoke-WebRequest "$BaseUrl/app/adjuntos?id=$adjunto" -WebSession $auth -UseBasicParsing
    Check 'Descarga protegida del adjunto' ($download.StatusCode -eq 200 -and ($download.Headers['Content-Type'] -join ' ').Contains('image/png'))
    $external=Invoke-WebRequest "$BaseUrl/app/consultas" -Method Post -WebSession $auth -Body @{csrf=$token;accion='crear';paciente=$patientId;especialista='Especialista ficticio';motivo=$marker} -UseBasicParsing
    Check 'Registro de consulta externa' ($external.Content.Contains('Registro guardado correctamente.'))
    @{Resultado='OK';Pruebas=7;Fecha=(Get-Date -Format o)}|ConvertTo-Json|Set-Content -LiteralPath (Join-Path $PSScriptRoot '..\runtime\verificacion-formularios.json') -Encoding utf8
}finally{
    # Solo se eliminan los registros creados por esta ejecución, identificados por un GUID.
    $id=& $sqlcmd -S 'lpc:.' -E -C -l 5 -d SmyLive -h -1 -W -Q "SET NOCOUNT ON; SELECT id FROM paciente WHERE nombre=N'$marker';"
    $validId=$id|Where-Object{$_ -match '^\d+$'}|Select-Object -First 1
    if($validId){
        $patientId=[int]$validId
        $files=& $sqlcmd -S 'lpc:.' -E -C -l 5 -d SmyLive -h -1 -W -Q "SET NOCOUNT ON; SELECT archivo FROM adjunto WHERE paciente_id=$patientId;"
        & $sqlcmd -S 'lpc:.' -E -C -l 5 -b -d SmyLive -Q "SET NOCOUNT ON; SET XACT_ABORT ON; BEGIN TRANSACTION; DELETE FROM adjunto WHERE paciente_id=$patientId; DELETE FROM historia WHERE paciente_id=$patientId; DELETE FROM consulta_externa WHERE paciente_id=$patientId; DELETE FROM paciente WHERE id=$patientId AND nombre=N'$marker'; COMMIT;"
        if($LASTEXITCODE -ne 0){throw 'No se pudo limpiar el registro ficticio de prueba.'}
        foreach($name in $files){if($name -match '^[0-9a-f-]{36}\.png$'){$path=Join-Path $PSScriptRoot "..\runtime\data\adjuntos\$name";if(Test-Path -LiteralPath $path){Remove-Item -LiteralPath $path}}}
    }
    [GC]::Collect();[GC]::WaitForPendingFinalizers()
    if(Test-Path -LiteralPath $archivo){Remove-Item -LiteralPath $archivo}
}
