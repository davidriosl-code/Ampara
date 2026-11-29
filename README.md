# AMPARA

Aplicación Android para la **prevención, información y preparación familiar ante emergencias y riesgos naturales en Perú**.

## Equipo

- David Nikolas Ríos Luque — integración, identidad visual, navegación, asistente y validación final.
- Juan Manuel Ramírez — clima, mapas, GPS y capas territoriales.
- Noe Álvarez — mochila de emergencia, inventario y preparación familiar.
- Diego Luque — avisos, Firebase Cloud Messaging y reportes ciudadanos.

Los aportes individuales se conservan en el historial de Git.

## Funcionalidades

### Inicio y clima
- Consulta meteorológica mediante Open-Meteo.
- Selección entre Arequipa y Lima.
- Videos meteorológicos ilustrativos.
- Panel central de preparación.
- Resumen de mochila, avisos y reportes locales.

### Mapas
- Visualización con OpenStreetMap.
- Consulta de ubicación mediante GPS.
- Capas territoriales GeoPerú.
- Navegación y zoom.

Las capas territoriales no equivalen a alertas actuales ni certifican rutas seguras.

### Mochila y hogar
- Crear, editar, preparar y eliminar artículos.
- Catálogo organizado por categorías.
- Persistencia local con Room.
- Configuración de integrantes del hogar y mascotas.
- Recomendaciones preventivas.
- Guía consultable sin internet.

### Avisos y reportes
- Recepción de mensajes mediante Firebase Cloud Messaging, cuando está configurado.
- Avisos de demostración identificados como tales.
- Búsqueda y filtrado de mensajes.
- Registro local de reportes ciudadanos.
- Consulta y eliminación de reportes.

Los reportes no se envían automáticamente a autoridades ni a otros usuarios.
Los mensajes Firebase no son automáticamente avisos oficiales verificados.

### Asistente AMPARA
- Conversación con orientación preventiva sin internet.
- Consultas sobre sismos, huaicos, inundaciones, mochila y familia.
- Historial almacenado localmente.
- Eliminación del historial.
- Modo opcional de IA generativa mediante un backend HTTPS.

La IA generativa requiere servidor, Firebase Auth y proveedor de IA configurados.
Las claves del proveedor nunca deben incluirse en la aplicación Android.

### Diseño
- Interfaz Jetpack Compose.
- Identidad visual AMPARA.
- Liquid Glass y acentos ámbar.
- Navegación inferior animada.
- Videos originales de introducción y clima.
- Efectos táctiles sujetos a compatibilidad de Android.

## Tecnologías

- Kotlin y Jetpack Compose.
- Android SDK 35.
- Java 17.
- Gradle y KSP.
- Room.
- Open-Meteo.
- OpenStreetMap / osmdroid.
- GeoPerú WMS.
- Firebase Messaging y Firebase Auth.
- Node.js 22+ para el backend del asistente.

## Requisitos para ejecutar Android

1. Instalar Android Studio o Android SDK compatible.
2. Disponer de JDK 17.
3. Clonar el repositorio.
4. Abrir la carpeta `EcoResilia` en Android Studio.
5. Sincronizar Gradle.
6. Compilar la aplicación.

Desde PowerShell:

```powershell
cd EcoResilia
.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug
```

APK generado:

`EcoResilia/app/build/outputs/apk/debug/app-debug.apk`

Para compilar Android no se necesita instalar Python ni el backend Node.js.

## Pruebas completas

Desde la raíz del repositorio:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\VERIFICAR_AMPARA.ps1
```

El verificador ejecuta:
- Revisión de archivos esenciales.
- Comprobaciones básicas de configuración y secretos.
- Pruebas del backend Node.js.
- Pruebas unitarias de Android.
- Compilación debug.
- Comprobación de generación del APK.

La integración continua se define en:
`.github/workflows/ampara-ci.yml`

## Servicios externos

### Firebase

Consultar `FIREBASE_AMPARA_FCM.md`.

Colocar `google-services.json` en `EcoResilia/app/` únicamente para configuración local. El archivo está ignorado por Git.

Una compilación sin ese archivo no demuestra que FCM funcione.

### Asistente con IA

Consultar `ASISTENTE_AMPARA_COMMIT26.md`.

El servidor se encuentra en `ASISTENTE_NUBE/`.

Las credenciales se configuran exclusivamente como variables de entorno del servidor.

Ejemplo de compilación con un servidor HTTPS ya desplegado:

```powershell
cd EcoResilia
.\gradlew.bat :app:assembleDebug -PamparaAssistantProxyUrl=https://TU-SERVIDOR
```

No usar claves de IA como valores de `amparaAssistantProxyUrl`.

## Documentación y evidencias

- `PRUEBAS_FASE_JUAN.md`
- `PRUEBAS_FASE_NOE.md`
- `PRUEBAS_FASE_DIEGO.md`
- `RESTAURACION_VISUAL_AMPARA.md`
- `ADAPTACION_VISUAL_COMMIT24.md`
- `INTEGRACION_FUNCIONAL_COMMIT25.md`
- `ASISTENTE_AMPARA_COMMIT26.md`
- `LIQUID_GLASS_COMMIT27.md`
- `CHECKLIST_FINAL_AMPARA.md`
- `INFORME_FINAL_AMPARA.md`

## Límites importantes

AMPARA es una herramienta educativa y preventiva.

No detecta automáticamente emergencias, no certifica edificaciones, no despacha auxilio y no sustituye las indicaciones oficiales de INDECI, SENAMHI, Defensa Civil y demás autoridades competentes.

La compilación y las pruebas JUnit no sustituyen las pruebas de uso en un dispositivo físico.