param()

$ErrorActionPreference = "Stop"

$RAIZ = Split-Path -Parent $PSScriptRoot
$APP = Join-Path $RAIZ "EcoResilia"
$BACKEND = Join-Path $RAIZ "ASISTENTE_NUBE"

Write-Host ""
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "VERIFICACION INTEGRAL AMPARA" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan

if (-not (Test-Path (Join-Path $RAIZ ".git"))) {
    throw "No se encontro el repositorio."
}

$REQUERIDOS = @(
    "EcoResilia/gradlew.bat",
    "EcoResilia/app/build.gradle.kts",
    "EcoResilia/app/src/main/AndroidManifest.xml",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/AmparaNavigation.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/WeatherHomeScreen.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/AmparaMapScreen.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/EmergencyBagScreen.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/EmergencyAlertsScreen.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/AssistantScreen.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/AmparaAssistantRoute.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/ui/AmparaTouchSurface.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/data/OfflineEmergencyGuide.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/data/EmergencyBagDatabase.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/data/CitizenReportStore.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/data/SafetyAssistant.kt",
    "EcoResilia/app/src/main/java/com/ecoresilia/app/data/AssistantNetworkRepository.kt",
    "ASISTENTE_NUBE/package.json",
    "ASISTENTE_NUBE/server.mjs",
    "ASISTENTE_NUBE/tests/backend.test.mjs"
)

foreach ($RELATIVA in $REQUERIDOS) {
    $ARCHIVO = Join-Path $RAIZ $RELATIVA

    if (-not (Test-Path $ARCHIVO)) {
        throw "Falta un archivo esencial: $RELATIVA"
    }
}

Write-Host "ARCHIVOS ESENCIALES: OK" -ForegroundColor Green

# Comprobar archivos privados rastreados o pendientes
Push-Location $RAIZ
try {
    $ARCHIVOS = @(
        git ls-files --cached --others --exclude-standard
    )

    if ($LASTEXITCODE -ne 0) {
        throw "No se pudo consultar Git."
    }
}
finally {
    Pop-Location
}

$SECRETOS_PROHIBIDOS = @(
    '(^|/)google-services\.json$',
    '(^|/)\.env(\..*)?$',
    '\.(jks|keystore)$',
    '(^|/)local\.properties$'
)

foreach ($ARCHIVO in $ARCHIVOS) {
    foreach ($PATRON in $SECRETOS_PROHIBIDOS) {
        if ($ARCHIVO -match $PATRON) {
            if ($ARCHIVO -notmatch '(^|/)\.env\.example$') {
                throw "Archivo sensible rastreado: $ARCHIVO"
            }
        }
    }
}

# Búsqueda limitada de patrones de claves conocidas.
# No reemplaza una auditoria exhaustiva de secretos.
$PATRONES_CLAVES = @(
    'AIza[A-Za-z0-9_-]{25,}',
    'sk-[A-Za-z0-9_-]{20,}',
    'ghp_[A-Za-z0-9]{30,}',
    'github_pat_[A-Za-z0-9_]{40,}',
    '-----BEGIN (RSA |EC |OPENSSH )?PRIVATE KEY-----'
)

foreach ($RELATIVA in $ARCHIVOS) {
    if (
        $RELATIVA -notmatch '\.(kt|kts|mjs|js|json)$' -or
        $RELATIVA -match '(^|/)(node_modules|build)/'
    ) {
        continue
    }

    $ARCHIVO = Join-Path $RAIZ $RELATIVA

    if (-not (Test-Path $ARCHIVO)) {
        continue
    }

    $CONTENIDO = [IO.File]::ReadAllText($ARCHIVO)

    foreach ($PATRON in $PATRONES_CLAVES) {
        if ($CONTENIDO -match $PATRON) {
            throw "Posible clave detectada en: $RELATIVA"
        }
    }
}

Write-Host "REVISION BASICA DE SECRETOS: OK" -ForegroundColor Green

$GRADLE = [IO.File]::ReadAllText(
    (Join-Path $APP "app/build.gradle.kts")
)

if (
    $GRADLE -notmatch 'firebase-bom:33\.5\.1' -or
    $GRADLE -notmatch 'ASSISTANT_PROXY_URL'
) {
    throw "La configuracion de Firebase o del asistente cambio."
}

Write-Host "CONFIGURACION ANDROID: OK" -ForegroundColor Green

# Node.js
$NODE = Get-Command node -ErrorAction SilentlyContinue

if (-not $NODE) {
    throw "Node.js no disponible. Se requiere Node 22 o superior."
}

$VERSION_NODE = [int](
    & node -p "process.versions.node.split('.')[0]"
)

if ($LASTEXITCODE -ne 0 -or $VERSION_NODE -lt 22) {
    throw "Version de Node incompatible."
}

Write-Host ""
Write-Host "PRUEBAS BACKEND..." -ForegroundColor Cyan

Push-Location $BACKEND
try {
    & node --test

    if ($LASTEXITCODE -ne 0) {
        throw "Fallaron las pruebas del backend."
    }
}
finally {
    Pop-Location
}

Write-Host "BACKEND: OK" -ForegroundColor Green

# Android
Write-Host ""
Write-Host "PRUEBAS Y COMPILACION ANDROID..." -ForegroundColor Cyan

Push-Location $APP
try {
    & .\gradlew.bat `
        :app:testDebugUnitTest `
        :app:assembleDebug `
        --no-daemon `
        --console=plain

    if ($LASTEXITCODE -ne 0) {
        throw "Fallaron las pruebas o la compilacion Android."
    }
}
finally {
    Pop-Location
}

$APK = Join-Path $APP (
    "app\build\outputs\apk\debug\app-debug.apk"
)

if (-not (Test-Path $APK)) {
    throw "Gradle termino pero no se encontro el APK."
}

$TAMANO = [math]::Round(
    (Get-Item $APK).Length / 1MB,
    2
)

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "VALIDACION LOCAL SUPERADA" -ForegroundColor Green
Write-Host "PRUEBAS BACKEND: OK" -ForegroundColor Green
Write-Host "PRUEBAS ANDROID: OK" -ForegroundColor Green
Write-Host "APK GENERADO: $TAMANO MB" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green

Write-Host ""
Write-Host "APK: $APK"
Write-Host "Las pruebas manuales aun deben verificarse."