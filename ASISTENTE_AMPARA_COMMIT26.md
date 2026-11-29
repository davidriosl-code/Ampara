# AMPARA - Commit 26 - Asistente inteligente

Responsable: David Nikolas Rios Luque

## Funciones integradas

1. Pantalla conversacional original de AMPARA.
2. Interfaz Liquid Glass.
3. Recomendaciones preventivas sin internet.
4. Respuestas sobre sismos, huaicos e inundaciones.
5. Consejos para mochila, familia y mascotas.
6. Historial local de conversacion.
7. Opcion de eliminar historial.
8. Configuracion para backend HTTPS.
9. Autenticacion con Firebase Auth.
10. Conexion con IA generativa mediante servidor.
11. Fallback a orientacion local si falla la red.
12. Pruebas JUnit del asistente.
13. Backend Node.js recuperado del proyecto original.

## Importante

El asistente local NO utiliza un LLM.

La IA generativa requiere un backend real desplegado
y configurado. No se considera activa por incluir
el codigo fuente.

La app no debe incluir claves GEMINI_API_KEY,
OPENROUTER_API_KEY ni NVIDIA_API_KEY.

## Configuracion para usar IA en linea

1. Desplegar ASISTENTE_NUBE en un servidor HTTPS.
2. Configurar FIREBASE_PROJECT_ID.
3. Configurar AI_PROVIDER y AI_MODEL.
4. Configurar la API key del proveedor en el servidor.
5. Activar autenticacion anonima en Firebase Auth
   si se utilizara ese mecanismo.
6. Colocar google-services.json en EcoResilia/app/
   sin publicarlo en GitHub.
7. Compilar Android utilizando:

gradlew.bat :app:assembleDebug -PamparaAssistantProxyUrl=https://TU-SERVIDOR

La URL no es una clave privada.

El servidor original acepta Gemini, NVIDIA
y OpenRouter. La disponibilidad real depende
del despliegue y de las credenciales.

## Seguridad

- El chat no recibe avisos oficiales en vivo.
- Las respuestas no certifican rutas de evacuacion.
- Las consultas en linea requieren consentimiento
  del usuario mediante el interruptor.
- La conversacion se guarda localmente
  hasta que se borre o se eliminen los datos.
- No compartir datos personales sensibles.
- Ante peligro real contactar a las autoridades.

## Pruebas

Android:
gradlew.bat :app:testDebugUnitTest :app:assembleDebug

Backend:
cd ASISTENTE_NUBE
node --test