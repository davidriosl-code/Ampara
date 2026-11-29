# AMPARA - Pruebas de la fase de Juan

Responsable: Juan Manuel Ramírez
Rama: feature/clima-mapas-juan

## Pruebas automáticas

Ejecutar:

    gradlew.bat :app:testDebugUnitTest :app:assembleDebug

Las pruebas unitarias verifican:
- Cálculo de coordenadas de teselas
- Límites geográficos del mapa
- Generación de solicitudes WMS
- Rechazo de niveles de zoom inválidos
- Rechazo de coordenadas no numéricas

## Verificaciones manuales pendientes

Marcar una casilla solamente cuando se haya probado.

- [ ] La aplicación abre correctamente
- [ ] Inicio consulta el clima de Arequipa
- [ ] Inicio consulta el clima de Lima
- [ ] El botón Actualizar realiza una nueva consulta
- [ ] Sin conexión aparece un mensaje de error
- [ ] El mapa permite desplazamiento y zoom
- [ ] El mapa puede centrarse en Arequipa
- [ ] El mapa puede centrarse en Lima
- [ ] GPS solicita permiso de ubicación
- [ ] GPS funciona cuando se concede permiso
- [ ] El mapa funciona cuando se deniega el permiso
- [ ] La capa Ninguna conserva el mapa base
- [ ] La capa Inundación informa disponibilidad o error
- [ ] La capa Movimientos en masa informa disponibilidad o error

## Observaciones

Anotar aquí resultados, fallos encontrados y
correcciones realizadas durante las pruebas.

Las capas GEOPERÚ muestran información territorial.
No deben interpretarse como alertas de emergencia
en tiempo real.