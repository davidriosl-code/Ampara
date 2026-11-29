# AMPARA - Verificacion de la fase de Noe

Responsable: Noe Alvarez
Rama: feature/mochila-emergencia-noe
Commits: 13 al 18

## Pruebas automaticas

Ejecutar desde EcoResilia:

gradlew.bat :app:testDebugUnitTest :app:assembleDebug --no-daemon --console=plain

Registrar el resultado real de Gradle.

## Comprobaciones manuales

Marcar cada caso solo despues de probarlo:

- [ ] Crear un articulo valido.
- [ ] Rechazar un nombre vacio.
- [ ] Rechazar una cantidad igual a cero.
- [ ] Rechazar cantidades superiores a 999.
- [ ] Editar nombre, categoria y cantidad.
- [ ] Marcar un articulo preparado.
- [ ] Verificar que cambia el porcentaje.
- [ ] Eliminar un articulo con confirmacion.
- [ ] Agregar un articulo desde el catalogo.
- [ ] Filtrar el catalogo por categoria.
- [ ] Cerrar y volver a abrir la aplicacion: comprobar Room.
- [ ] Configurar adultos, niños, bebes y mascotas.
- [ ] Comprobar recomendaciones personalizadas.
- [ ] Cerrar y abrir: comprobar perfil guardado.
- [ ] Activar modo avion y consultar la guia.
- [ ] Volver a activar internet y revisar Inicio y Mapa.

## Alcance

Las pruebas JUnit verifican logica de negocio.
La persistencia Room, la interfaz Compose y la
experiencia en modo avion requieren pruebas
manuales o pruebas instrumentadas adicionales.

No registrar como aprobada una prueba no ejecutada.