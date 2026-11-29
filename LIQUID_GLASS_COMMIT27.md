# AMPARA - Commit 27

Responsable: David Nikolas Rios Luque

## Refinamiento Liquid Glass

- Dock translucido sin sombras grises.
- Burbuja de seleccion animada.
- Reflejos suaves y tonos ambar.
- Semantica accesible de navegacion.
- Efecto tactil Liquid Glass usando
  el shader recuperado en el commit 23.
- Desactivacion de refraccion sobre el mapa.
- Retorno a Inicio desde Avisos,
  Asistente y Guia.
- Tarjeta meteorologica cinematografica.
- Orbe de cristal con simbolo meteorologico.
- Transicion visual al actualizar.
- Clasificacion de codigos WMO.
- Pruebas unitarias de condiciones climaticas.

## Funciones que no se reemplazan

- Open-Meteo y consulta de ciudades.
- GPS y capas territoriales GEOPERU.
- Mochila Room.
- Preparacion familiar.
- Firebase Cloud Messaging.
- Reportes ciudadanos.
- Asistente preventivo y su backend.
- Videos originales de AMPARA.

## Limitaciones

Los videos meteorologicos son ilustrativos.
La tarjeta no genera pronosticos nuevos.
Las alertas no se consideran verificadas
sin confirmar su fuente oficial.
La refraccion depende de Android y del
soporte grafico del dispositivo.

## Verificacion

gradlew.bat :app:testDebugUnitTest :app:assembleDebug

El commit 28 completara las pruebas generales,
la documentacion y la integracion final.