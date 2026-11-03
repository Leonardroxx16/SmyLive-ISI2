param([string]$BaseUrl='http://127.0.0.1:8090/smylive')
$ErrorActionPreference='Stop'
function Token($html){$m=[regex]::Match($html,'name=["'']csrf["''] value=["'']([^"'']+)');if(-not $m.Success){throw 'No se encontró el token CSRF'};return $m.Groups[1].Value}
$checks=@()
function Check($name,$value){if(-not $value){throw "Falló: $name"};$script:checks+=$name;Write-Host "OK $name"}
function Status($url,$session){$r=Invoke-WebRequest -Uri $url -WebSession $session -SkipHttpErrorCheck -UseBasicParsing;return $r.StatusCode}
$landing=Invoke-WebRequest "$BaseUrl/" -UseBasicParsing
Check 'Landing pública' ($landing.StatusCode -eq 200 -and $landing.Content.Contains('SMYLIVE'))
$experience=Invoke-WebRequest "$BaseUrl/experiencia.html" -UseBasicParsing
Check 'Landing interactiva sin CDN' ($experience.StatusCode -eq 200 -and -not $experience.Content.Contains('https://cdn.tailwindcss.com'))
$login=Invoke-WebRequest "$BaseUrl/login" -SessionVariable adminSession -UseBasicParsing
$token=Token $login.Content
$bad=Invoke-WebRequest "$BaseUrl/login" -Method Post -WebSession $adminSession -Body @{correo='admin@smylive.local';clave='SmyLive2026!';csrf='invalido'} -SkipHttpErrorCheck -UseBasicParsing
Check 'CSRF inválido rechazado' ($bad.StatusCode -eq 403)
$admin=Invoke-WebRequest "$BaseUrl/login" -Method Post -WebSession $adminSession -Body @{correo='admin@smylive.local';clave='SmyLive2026!';csrf=$token} -UseBasicParsing
Check 'Inicio de sesión y dashboard' ($admin.StatusCode -eq 200 -and $admin.Content.Contains('Buen día'))
Check 'Tildes y eñes UTF-8' ($admin.Content.Contains('Administración') -and -not $admin.Content.Contains('clÃ'))
foreach($module in @('pacientes','citas','horarios','historias','planes','pagos','insumos','compras','proveedores','consultas','notificaciones','reportes')){
    $response=Invoke-WebRequest "$BaseUrl/app/$module" -WebSession $adminSession -UseBasicParsing
    Check "Vista $module" ($response.StatusCode -eq 200 -and -not $response.Content.Contains('No se pudo completar la operación.'))
}
$historia=Invoke-WebRequest "$BaseUrl/app/historias?paciente=1" -WebSession $adminSession -UseBasicParsing
Check 'Expediente individual' ($historia.StatusCode -eq 200 -and $historia.Content.Contains('Registrar evolución'))
Check 'Recibo interno' ((Status "$BaseUrl/app/comprobante?id=1" $adminSession) -eq 200)
$csv=Invoke-WebRequest "$BaseUrl/app/reportes?formato=csv" -WebSession $adminSession -UseBasicParsing
Check 'Exportación CSV' ($csv.StatusCode -eq 200 -and ($csv.Headers['Content-Type'] -join ' ').StartsWith('text/csv'))
$assistantLogin=Invoke-WebRequest "$BaseUrl/login" -SessionVariable assistantSession -UseBasicParsing
$assistant=Invoke-WebRequest "$BaseUrl/login" -Method Post -WebSession $assistantSession -Body @{correo='asistente@smylive.local';clave='SmyLive2026!';csrf=(Token $assistantLogin.Content)} -UseBasicParsing
Check 'Rol asistente entra al panel' ($assistant.StatusCode -eq 200)
Check 'Historia clínica protegida por rol' ((Status "$BaseUrl/app/historias?paciente=1" $assistantSession) -eq 403)
Check 'Cobranza protegida por rol' ((Status "$BaseUrl/app/pagos" $assistantSession) -eq 403)
Check 'Asistente puede acceder a inventario' ((Status "$BaseUrl/app/insumos" $assistantSession) -eq 200)
$report=@{Fecha=(Get-Date -Format o);BaseUrl=$BaseUrl;Pruebas=$checks.Count;Resultado='OK';Comprobaciones=$checks}
$report|ConvertTo-Json -Depth 4|Set-Content -LiteralPath (Join-Path $PSScriptRoot '..\runtime\verificacion-http.json') -Encoding utf8
Write-Host "$($checks.Count) comprobaciones HTTP satisfactorias."
