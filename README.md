# Nodo Cívico — Entregable 2 (35%)

**Avance: persistencia local + lógica offline.**

Acumula sobre el Entregable 1 e incorpora todo lo pedido para E2:

- Base de datos local con **Room** (`AppDatabase`, `ReportDao`, `ReminderDao`).
- Entidades: `Report`, `Reminder`.
- Patrón Repository (`ReportRepository`).
- CRUD completo del reporte: crear, listar, ver detalle, editar, avanzar
  estado, eliminar.
- Formularios con validaciones básicas (campos obligatorios).
- Estados vacío / carga manejados en lista.
- Pantalla de **recordatorios** locales con persistencia.
- Pantalla de preferencias (tema, notificaciones, filtro) en SharedPreferences.
- Funciona completamente sin internet.

## Pendiente para Entregable 3
- Consumo real de la API REST.
- 2+ BroadcastReceiver funcionales.
- Indicador de conexión y sincronización.
- Notificaciones locales para recordatorios.
- Pantallas de zona, sync y perfil.
