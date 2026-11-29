# AMPARA - Firebase Cloud Messaging

Responsable: Diego Luque
Commit: 21
Rama: feature/avisos-reportes-diego

## Estado de la integracion

Se incorpora el SDK Firebase Cloud Messaging a AMPARA.

- Servicio receptor de mensajes FCM.
- Bandeja local de mensajes recibidos.
- Avisos incorporados al listado de la app.
- Permiso de notificaciones en Android 13 o superior.
- Activacion voluntaria desde Avisos.
- Pruebas unitarias del parser.
- Todos los mensajes entrantes se consideran no verificados.

La compilacion sin google-services.json NO equivale
a una conexion Firebase funcional.

## Configurar un proyecto real

1. Entrar en https://console.firebase.google.com/
2. Crear un proyecto o seleccionar uno existente.
3. Registrar una app Android.
4. Nombre de paquete: com.ecoresilia.app
5. Descargar google-services.json.
6. Copiarlo a EcoResilia/app/google-services.json
7. No subir ese archivo al repositorio.
8. Compilar e instalar en un dispositivo compatible
   con Google Play Services.
9. Abrir Avisos y tocar Activar notificaciones.
10. Enviar un mensaje de prueba autorizado desde
    el proyecto Firebase.

## Datos admitidos por el receptor

Para mensajes FCM de tipo data:

- title: titulo del aviso
- body: descripcion
- category: SISMO, INUNDACION, DESLIZAMIENTO,
  LLUVIAS, INCENDIO u OTROS

Los mensajes de datos son apropiados para registrar
avisos incluso cuando la app esta en segundo plano,
sujeto a las condiciones de entrega de Android y FCM.

No se debe incluir una clave privada ni una cuenta
de servicio Firebase dentro de la app Android.

## Seguridad y limitaciones

Firebase transmite mensajes, pero no verifica si
representan alertas oficiales.

Todo mensaje se guarda con
isOfficialVerified = false.

Los avisos recibidos se guardan localmente en este
dispositivo, con un limite de 50 registros.

La fecha registrada es la hora de recepcion, no
necesariamente la hora del evento.

Para una integracion de produccion faltan:

- Definir el servidor emisor autorizado.
- Validar autenticidad y procedencia de cada aviso.
- Gestionar registro y revocacion de dispositivos.
- Verificar permisos y entrega en segundo plano.
- Probar mensajes reales con Firebase configurado.