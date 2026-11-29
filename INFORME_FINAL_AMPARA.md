# AMPARA - Informe técnico de integración final

Fecha de preparación: 29 de noviembre de 2026.

## 1. Objetivo

Integrar en una aplicación Android las funcionalidades desarrolladas
por los integrantes del equipo, manteniendo un diseño visual
coherente y pruebas reproducibles.

## 2. Responsabilidades

| Integrante | Área |
|---|---|
| David Nikolas Ríos Luque | Integración, Liquid Glass, asistente y cierre |
| Juan Manuel Ramírez | Clima, mapas y GPS |
| Noe Álvarez | Mochila, hogar y guía de prevención |
| Diego Luque | Avisos, Firebase y reportes |

## 3. Arquitectura

- Presentación: Jetpack Compose.
- Navegación: AmparaNavigation.
- Datos meteorológicos: WeatherRepository/Open-Meteo.
- Mapas: osmdroid, GPS y capas GeoPerú.
- Persistencia de inventario: Room.
- Configuración familiar y reportes: almacenamiento local.
- Mensajería: Firebase Cloud Messaging.
- Asistente offline: SafetyAssistant.
- Asistente online opcional: backend Node.js, HTTPS y Firebase Auth.

## 4. Integración de David

- Commit 23: recuperación de identidad y Liquid Glass.
- Commit 24: adaptación visual de los módulos y clima animado.
- Commit 25: panel integrado y guía sin conexión.
- Commit 26: asistente preventivo y backend.
- Commit 27: refinamiento visual y pruebas meteorológicas.
- Commit 28: documentación, verificación y CI.

El historial Git es la referencia para la autoría exacta.

## 5. Verificación automatizada

Comando:

`powershell.exe -NoProfile -ExecutionPolicy Bypass -File .\scripts\VERIFICAR_AMPARA.ps1`

Este comando comprueba archivos, realiza controles básicos
de secretos y configuración, ejecuta Node.js, JUnit y Gradle,
y comprueba que se genera el APK debug.

El resultado debe obtenerse de la ejecución real del comando.

El workflow `ampara-ci.yml` permite repetir una parte de estas
pruebas automáticamente en GitHub Actions.

## 6. Verificaciones manuales

Las pruebas de interfaz, GPS, sensores, conexión real a Firebase,
reproducción multimedia y experiencia de usuario requieren
un dispositivo o emulador.

La lista de verificación está en `CHECKLIST_FINAL_AMPARA.md`.

Ninguna prueba manual se considera aprobada por este documento.

## 7. Consideraciones de seguridad

- No publicar google-services.json.
- No publicar variables de entorno ni claves privadas.
- El backend debe proteger el acceso al proveedor de IA.
- No presentar reportes locales como reportes oficiales.
- No interpretar automáticamente mensajes FCM como verificados.
- No tratar videos meteorológicos como pronósticos adicionales.
- No afirmar cobertura de GPS o mapas sin pruebas reales.

## 8. Entrega final

La integración final debe realizarse mediante Pull Request
desde `feature/interfaz-original-david` a `main`.

Se recomienda revisar las comprobaciones automáticas antes del merge.

Utilizar merge commit, no squash, para conservar el historial
y la autoría individual del equipo.

Un merge puede añadir un commit técnico adicional al historial,
independiente de los 28 commits de desarrollo previstos.