# AMPARA - Checklist final del equipo

Este documento separa las pruebas automatizadas de las verificaciones
manuales. No marcar pruebas como aprobadas sin ejecutarlas.

## Pruebas automatizadas

- [ ] Ejecutar `scripts/VERIFICAR_AMPARA.ps1`.
- [ ] Confirmar pruebas JUnit sin errores.
- [ ] Confirmar pruebas Node.js sin errores.
- [ ] Confirmar generación de APK debug.
- [ ] Revisar estado de GitHub Actions tras publicar el commit.
- [ ] Revisar que no se hayan publicado credenciales.

## Experiencia visual - David

- [ ] Se reproduce la introducción de AMPARA.
- [ ] Se muestra el diseño Liquid Glass.
- [ ] El dock navega entre Inicio, Mapa, Mochila y Asistente.
- [ ] El corazón superior abre Avisos.
- [ ] La animación táctil no impide pulsar botones.
- [ ] El mapa conserva gestos de desplazamiento y zoom.
- [ ] El video soleado corresponde al clima soleado.
- [ ] La lluvia usa el video de lluvia.
- [ ] No se cambia erróneamente de sol a lluvia.
- [ ] Los textos son legibles en pantallas claras.
- [ ] La interfaz funciona con diferentes tamaños de pantalla.

## Clima y mapas - Juan

- [ ] Consultar clima de Arequipa.
- [ ] Consultar clima de Lima.
- [ ] Actualizar datos meteorológicos.
- [ ] Revisar el comportamiento sin internet.
- [ ] Verificar permiso y ubicación GPS.
- [ ] Comprobar el mapa al denegar GPS.
- [ ] Revisar las capas GeoPerú.
- [ ] Confirmar que las capas no se presentan como alertas actuales.

## Mochila y preparación - Noe

- [ ] Agregar, editar y eliminar artículos.
- [ ] Validar cantidades incorrectas.
- [ ] Marcar artículos preparados.
- [ ] Comprobar cálculo del porcentaje.
- [ ] Cerrar y abrir la aplicación para verificar Room.
- [ ] Configurar el perfil familiar.
- [ ] Verificar recomendaciones para niños, mayores y mascotas.
- [ ] Comprobar guía sin conexión.

## Avisos y reportes - Diego

- [ ] Abrir y filtrar avisos.
- [ ] Diferenciar demostraciones de avisos reales.
- [ ] Comprobar el estado de FCM.
- [ ] Probar entrega real de FCM solo si está configurado.
- [ ] Crear reportes ciudadanos.
- [ ] Filtrar y eliminar reportes.
- [ ] Confirmar persistencia local.
- [ ] Comprobar que no se afirma que los reportes se enviaron.

## Asistente - David

- [ ] Obtener respuestas locales sin internet.
- [ ] Consultar sismos, huaicos y mochila.
- [ ] Abrir el historial de conversación.
- [ ] Limpiar historial.
- [ ] Verificar que la IA en línea indica falta de configuración.
- [ ] Si existe backend desplegado, comprobar autenticación y respuesta.
- [ ] Comprobar que no aparecen claves de IA en el repositorio.

## Integración

- [ ] Confirmar que los 28 commits previstos existen.
- [ ] Abrir el Pull Request de la rama de David.
- [ ] Revisar archivos modificados.
- [ ] Revisar que CI pase.
- [ ] Integrar mediante merge commit, sin squash.
- [ ] Confirmar que `main` contiene los cambios de David.
- [ ] Confirmar autoría individual de todos los integrantes.

## Evidencias

Adjuntar capturas de las pruebas ejecutadas realmente.
No confundir una compilación correcta con una prueba de interfaz.