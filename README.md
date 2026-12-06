# 🛡️ AMPARA — Sistema de Control y Prevención de Riesgos Naturales

**Eslogan:** «Prepárate hoy, cuida a los tuyos».

**Descripción:** AMPARA es una aplicación Android orientada a fortalecer la preparación de las familias peruanas ante sismos, huaicos, inundaciones y otras emergencias. Reúne información meteorológica, mapas, preparación del hogar, inventario de mochila, avisos y un asistente preventivo. Prioriza el acceso a orientaciones locales aun cuando no hay internet; las consultas de IA generativa son opcionales y requieren servicios externos configurados.

**Enlaces oficiales**

- 🎬 **Video demostrativo en YouTube:** https://youtu.be/FrTR5n6hk24?si=FMX0-gclpsTi2g1O
- 🏛️ **Ficha del proyecto en Vitrina Tecsup:** https://vitrina.xrlabs.lat/proyectos/ampara---sistema-de-control-y-prevencion-de-riesgos-naturales
- 💻 **Repositorio de código fuente del equipo:** https://github.com/davidriosl-code/Ampara

## 📸 Capturas reales de la aplicación

La ficha de [AMPARA en Vitrina Tecsup](https://vitrina.xrlabs.lat/proyectos/ampara---sistema-de-control-y-prevencion-de-riesgos-naturales) reúne las capturas y la demostración del producto. **Para cumplir también el requisito de tres capturas incrustadas directamente en este README, aún deben agregarse al repositorio los archivos de pantalla reales** (por ejemplo, Inicio/Clima, Mochila y Asistente). No se utilizan renders o imágenes simuladas como evidencia de ejecución.

## 🧱 Stack tecnológico y arquitectura

| Capa | Tecnología | Uso |
| --- | --- | --- |
| App Android | Kotlin, Jetpack Compose, Material Design 3 | Pantallas y componentes Liquid Glass |
| Ejecución | Android SDK 35, Java 17, Gradle, KSP | Compilación y gestión de dependencias |
| Persistencia local | Room y almacenamiento local | Inventario, perfil familiar, reportes e historial |
| Tareas asíncronas | Kotlin Coroutines y Flow | Consultas y observación de datos |
| Mapas y clima | osmdroid/OpenStreetMap, GPS, GeoPerú WMS, Open-Meteo | Cartografía, ubicación y datos meteorológicos |
| Mensajería y autenticación | Firebase Cloud Messaging y Firebase Auth | Avisos recibidos y autenticación opcional del asistente |
| Servicio de IA | Node.js 22+, HTTPS y API de modelo configurada en servidor | Generación remota de respuestas preventivas |
| Calidad | JUnit, pruebas Node.js, GitHub Actions | Pruebas automáticas y compilación del APK |

**Flujo de datos:** interfaz Compose → módulos de navegación/estado → repositorios y almacenes locales o servicios externos → actualización de la interfaz. Se utilizan Coroutines/Flow donde corresponde. La arquitectura contiene separación parcial de fuentes de datos, pero **no se afirma una implementación MVVM/UDF completa en todas las pantallas** sin una revisión específica de ViewModels y StateFlow.

## 🤖 Componente inteligente: con y sin internet

- **Sin internet:** `SafetyAssistant` proporciona orientación preventiva local basada en reglas y palabras clave, con información sobre sismos, huaicos, inundaciones, mochila, mascotas y preparación familiar. **No es un modelo generativo ni realiza inferencia de IA**.
- **Con internet (opcional):** `AssistantNetworkRepository` permite consultar un modelo generativo mediante un backend Node.js HTTPS y autenticación Firebase, si se ha configurado el servidor y el proveedor de IA. La clave del proveedor se mantiene en el servidor, nunca en el APK.
- **Fallback:** cuando la consulta remota falla, el asistente informa al usuario y ofrece una respuesta preventiva local. Conserva historial local y ofrece opción de borrado.

La app no confirma alertas oficiales ni reemplaza indicaciones de Defensa Civil. La mensajería Nearby/Bluetooth entre dispositivos es una idea de evolución; **no se presenta como función implementada o probada en esta versión**.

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
## Despliegue e infraestructura en la nube

AMPARA cuenta con una arquitectura que permite desplegar
su backend Node.js en servicios de computacion en la nube.

### Amazon Web Services (AWS)

Propuesta de infraestructura para el despliegue en AWS:

- Amazon EC2: alojamiento del backend Node.js.
- Amazon VPC: infraestructura de red.
- Security Groups: control de acceso al servidor.
- AWS Secrets Manager: gestion segura de credenciales.
- Amazon CloudWatch: monitoreo y registros del servidor.
- HTTPS: comunicacion segura entre Android y el backend.

### Procedimiento de despliegue en AWS

1. Crear una instancia EC2 con Linux.
2. Configurar los permisos de red y seguridad.
3. Instalar Node.js 22 o superior.
4. Clonar el repositorio de AMPARA.
5. Configurar las variables de entorno del asistente.
6. Ejecutar el backend de ASISTENTE_NUBE.
7. Configurar HTTPS y verificar el endpoint /health.
8. Conectar la aplicacion Android al servidor.

### Arquitectura de comunicacion

Android (Kotlin + Jetpack Compose)
    -> HTTPS / REST API
    -> Backend Node.js
    -> Firebase Authentication
    -> Gemini API
    -> Respuesta JSON

### Estado del despliegue

El backend existente se encuentra desplegado en Render.
AWS constituye una alternativa de infraestructura
propuesta para escalabilidad y despliegue futuro.
La implementacion efectiva en AWS queda pendiente
de provisionamiento y validacion.

