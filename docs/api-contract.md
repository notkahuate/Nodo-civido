# Contrato API (borrador, Entregable 1)

Backend recomendado: Flask, JSON.

| Método | Ruta              | Descripción                  |
|--------|-------------------|------------------------------|
| GET    | /api/reports      | Listar reportes              |
| POST   | /api/reports      | Crear reporte                |
| GET    | /api/reports/{id} | Detalle de un reporte        |
| PUT    | /api/reports/{id} | Actualizar estado de reporte |
| GET    | /api/categories   | Listar categorías            |
| POST   | /api/users        | Registrar/identificar usuario|

Esquema JSON Report:
```
{
  "id": "uuid",
  "title": "string",
  "description": "string",
  "category": "Alumbrado|Aseo|Seguridad|Servicios",
  "priority": "Baja|Media|Alta",
  "location": "string",
  "status": "OPEN|IN_PROGRESS|CLOSED",
  "createdAt": 1715000000000
}
```
