# AMPARA - Pruebas de la fase de Diego

Responsable: Diego Luque
Commits: 19, 20, 21 y 22
Rama: feature/avisos-reportes-diego

## Pruebas automaticas

Desde EcoResilia ejecutar:

gradlew.bat :app:testDebugUnitTest :app:assembleDebug --no-daemon --console=plain

Registrar el resultado real del comando.

## Pruebas manuales

Marcar solo cuando cada caso haya sido probado:

- [ ] Abrir Inicio, Mapa, Mochila y Avisos.
- [ ] Mostrar las seis categorias de emergencia.
- [ ] Activar el modo demostracion.
- [ ] Buscar y filtrar avisos ficticios.
- [ ] Abrir y cerrar el detalle de un aviso.
- [ ] Verificar que la simulacion esta identificada.
- [ ] Revisar el estado de Firebase en Avisos.
- [ ] Confirmar que no se afirma recibir alertas oficiales.
- [ ] Abrir el formulario de reportes ciudadanos.
- [ ] Crear un reporte con datos validos.
- [ ] Rechazar un titulo demasiado corto.
- [ ] Rechazar una descripcion demasiado corta.
- [ ] Rechazar una zona vacia.
- [ ] Filtrar los reportes por categoria.
- [ ] Buscar reportes por distrito.
- [ ] Cerrar y reabrir la aplicacion: comprobar persistencia.
- [ ] Activar modo avion y revisar los reportes guardados.
- [ ] Cancelar la eliminacion de un reporte.
- [ ] Confirmar la eliminacion y comprobar el resultado.
- [ ] Verificar que los reportes se indican como NO enviados.

## Alcance y limitaciones

Los reportes son REGISTROS LOCALES del dispositivo.

No se envian automaticamente por Firebase.
No son denuncias oficiales ni alertas verificadas.
No se comparten con otros usuarios.

FCM requiere configuracion y una prueba de entrega
real para considerarse operacional.

Las pruebas JUnit validan reglas puras de negocio.
El almacenamiento Android y la interfaz Compose
requieren revision manual o pruebas instrumentadas.

No afirmar que una prueba se completo sin ejecutarla.