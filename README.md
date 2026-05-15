# Nodo Cívico — Entregable 1 (20%)

**Avance: estructura base y navegación.**

App Android orientada a reportes vecinales del barrio / conjunto / campus.
Esta primera entrega cubre el alcance pedido por la rúbrica del entregable 1:

- Proyecto Android creado y organizado.
- Definición del dominio principal (Report, Reminder, User, Category, Status).
- Navegación entre fragments con Navigation Component.
- Pantalla inicial (Splash), Login local, Home y dos vistas funcionales enlazadas
  (lista de reportes con datos mock + formulario de creación).
- Estructura preliminar de la interfaz coherente con el prototipo visual.
- Primer borrador del contrato de API (`docs/api-contract.md`).

## Cómo abrir
1. Android Studio Hedgehog o superior.
2. File → Open → carpeta del proyecto.
3. Esperar a que Gradle sincronice.
4. Ejecutar en emulador / dispositivo (minSdk 24).

## Pendiente para próximas entregas
- Persistencia local con Room (E2).
- API REST + 2 BroadcastReceiver + sync (E3).
- Más fragments (detalle, edición, recordatorios, zona, sync, perfil, settings).
