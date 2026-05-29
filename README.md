# Nodo Cívico — Entregable 3 (45%)

**Producto final integrado.**

Acumula los entregables 1 y 2 e integra todos los requisitos restantes:

- Consumo real de API REST con **Retrofit + OkHttp + Gson**
  (`com.nodocivico.app.net.ApiClient`).
- `SyncManager` que envía los reportes locales pendientes al servidor y marca
  `synced=true` con el `remoteId` recibido.
- Indicador visual de conectividad en la pantalla principal.
- Pantalla **Sincronización** con contadores (total / pendientes), botón
  manual y log de la última operación.
- 3 BroadcastReceiver funcionales:
  - `BootReceiver` — reprograma recordatorios tras reiniciar el dispositivo.
  - `ConnectivityReceiver` — detecta conexión y dispara sync automática.
  - `ReminderReceiver` — muestra notificación local al disparar un recordatorio.
- Notificaciones locales con `NotificationChannel`.
- 12 fragments funcionales:
  Splash, Login, Home, ReportList, ReportDetail, CreateReport, EditReport,
  Reminders, Zone, Sync, Profile, Settings.
- UI pulida coherente con el prototipo visual (cards, chips de estado,
  gradientes, paleta unificada).

## Notas de despliegue
La URL base de la API está en `ApiClient.BASE_URL`. Cambia ese valor a la URL
real del servidor Flask (por ejemplo `http://10.0.2.2:5000/api/` para el
emulador apuntando al backend local).
