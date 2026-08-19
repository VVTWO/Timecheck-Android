# TimeCheck — Backend Documentation

## Stack tecnológico

| Capa | Tecnología |
|------|-----------|
| Runtime | Node.js 20 LTS |
| Framework | Express.js |
| Base de datos | PostgreSQL 16 |
| ORM | Prisma |
| Autenticación | JWT (jsonwebtoken) |
| Encriptación | bcrypt |
| Validación | Zod |
| Variables de entorno | dotenv |

---

## Estructura del proyecto

```
timecheck-api/
├── src/
│   ├── config/
│   │   └── database.ts          # Configuración Prisma client
│   ├── middlewares/
│   │   ├── auth.middleware.ts   # Verificación JWT
│   │   └── role.middleware.ts   # Verificación de rol
│   ├── modules/
│   │   ├── auth/
│   │   │   ├── auth.controller.ts
│   │   │   ├── auth.service.ts
│   │   │   └── auth.routes.ts
│   │   ├── users/
│   │   │   ├── users.controller.ts
│   │   │   ├── users.service.ts
│   │   │   └── users.routes.ts
│   │   ├── attendance/
│   │   │   ├── attendance.controller.ts
│   │   │   ├── attendance.service.ts
│   │   │   └── attendance.routes.ts
│   │   ├── modules/
│   │   │   ├── modules.controller.ts
│   │   │   ├── modules.service.ts
│   │   │   └── modules.routes.ts
│   │   ├── vacations/
│   │   │   ├── vacations.controller.ts
│   │   │   ├── vacations.service.ts
│   │   │   └── vacations.routes.ts
│   │   └── notifications/
│   │       ├── notifications.controller.ts
│   │       ├── notifications.service.ts
│   │       └── notifications.routes.ts
│   └── app.ts                   # Entry point
├── prisma/
│   └── schema.prisma            # Esquema de base de datos
├── .env
└── package.json
```

---

## Base de datos relacional

### Diagrama de entidades

```
users ──────────── user_roles ──────────── roles
  │                                          │
  │                                     role_modules
  │                                          │
  ├──────────── attendance              modules
  │
  ├──────────── vacation_requests
  │               └── approver (users)
  │
  └──────────── notifications
```

### Tablas

#### `users`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | UUID | PK |
| name | VARCHAR | Nombre completo |
| email | VARCHAR | Único, para login |
| password_hash | VARCHAR | bcrypt |
| employee_id | VARCHAR | Número de nómina |
| department | VARCHAR | Departamento |
| position | VARCHAR | Puesto |
| profile_picture | VARCHAR | URL de imagen |
| is_active | BOOLEAN | Activo/inactivo |
| created_at | TIMESTAMP | Fecha de creación |

#### `roles`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | UUID | PK |
| name | VARCHAR | `empleado` \| `autorizador` |

#### `user_roles`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| user_id | UUID | FK → users |
| role_id | UUID | FK → roles |

#### `modules`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | UUID | PK |
| key | VARCHAR | `registro` \| `vacaciones` \| ... |
| title | VARCHAR | Nombre visible |
| icon | VARCHAR | SF Symbol name |
| description | VARCHAR | Descripción corta |
| is_active | BOOLEAN | Activo globalmente |
| sort_order | INT | Orden en el grid |

#### `role_modules`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| role_id | UUID | FK → roles |
| module_id | UUID | FK → modules |
| can_view | BOOLEAN | Puede ver el módulo |

#### `attendance`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | UUID | PK |
| user_id | UUID | FK → users |
| date | DATE | Fecha del registro |
| check_in | TIMESTAMP | Hora de entrada |
| check_out | TIMESTAMP | Hora de salida |
| type | ENUM | `present` \| `late` \| `absent` |
| location_lat | DECIMAL | Latitud GPS (opcional) |
| location_lng | DECIMAL | Longitud GPS (opcional) |
| created_at | TIMESTAMP | |

#### `vacation_requests`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | UUID | PK |
| user_id | UUID | FK → users (solicitante) |
| approver_id | UUID | FK → users (autorizador) |
| start_date | DATE | Inicio de vacaciones |
| end_date | DATE | Fin de vacaciones |
| status | ENUM | `pending` \| `approved` \| `rejected` |
| notes | TEXT | Comentarios |
| created_at | TIMESTAMP | |

#### `notifications`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | UUID | PK |
| user_id | UUID | FK → users |
| title | VARCHAR | Título |
| message | TEXT | Cuerpo del mensaje |
| type | ENUM | `attendance` \| `reminder` \| `system` |
| is_read | BOOLEAN | Leída o no |
| created_at | TIMESTAMP | |

---

## Perfilamiento de módulos

### Empleado
| Módulo | Puede ver | Notas |
|--------|-----------|-------|
| Registro | ✅ | Solo su propio check-in/out |
| Asistencia | ✅ | Solo su historial |
| Reportes | ✅ | Solo sus estadísticas |
| Perfil | ✅ | Solo su perfil |
| Notificaciones | ✅ | Solo las suyas |
| Vacaciones | ✅ | Puede solicitar |
| Directorio | ✅ | Solo lectura |
| Tareas | ✅ | Solo las suyas |
| Principios | ✅ | Solo lectura |
| Indicadores | ❌ | No disponible |

### Autorizador
| Módulo | Puede ver | Notas |
|--------|-----------|-------|
| Registro | ✅ | Su propio check-in/out |
| Asistencia | ✅ | Puede ver la de su equipo |
| Reportes | ✅ | De todos los empleados a su cargo |
| Perfil | ✅ | Su perfil |
| Notificaciones | ✅ | Las suyas + alertas de equipo |
| Vacaciones | ✅ | Puede aprobar/rechazar solicitudes |
| Directorio | ✅ | Solo lectura |
| Tareas | ✅ | Las suyas |
| Principios | ✅ | Solo lectura |
| Indicadores | ✅ | KPIs de su equipo |

---

## Endpoints

### Auth
```
POST   /api/auth/login          → Login, devuelve JWT + módulos permitidos
POST   /api/auth/logout         → Invalida token
POST   /api/auth/refresh        → Renueva JWT
```

### Users
```
GET    /api/users/me            → Perfil del usuario autenticado
PUT    /api/users/me            → Actualizar perfil
GET    /api/users               → [autorizador] Lista de empleados
GET    /api/users/:id           → [autorizador] Detalle de empleado
```

### Attendance
```
GET    /api/attendance          → Historial del usuario autenticado
GET    /api/attendance/:month   → Asistencia por mes (YYYY-MM)
POST   /api/attendance/checkin  → Registrar entrada
POST   /api/attendance/checkout → Registrar salida
GET    /api/attendance/team     → [autorizador] Asistencia del equipo
```

### Modules
```
GET    /api/modules             → Módulos permitidos según rol del usuario
```

### Vacations
```
GET    /api/vacations           → Solicitudes del usuario
POST   /api/vacations           → Crear solicitud
GET    /api/vacations/pending   → [autorizador] Solicitudes pendientes
PUT    /api/vacations/:id       → [autorizador] Aprobar o rechazar
```

### Notifications
```
GET    /api/notifications       → Notificaciones del usuario
PUT    /api/notifications/:id   → Marcar como leída
PUT    /api/notifications/read-all → Marcar todas como leídas
```

---

## Flujo de autenticación

```
1. App iOS → POST /api/auth/login { email, password }
2. Backend valida credenciales
3. Backend devuelve:
   {
     token: "JWT...",
     user: { id, name, email, role },
     modules: ["registro", "asistencia", "perfil", ...]
   }
4. App guarda token en Keychain
5. App renderiza solo los módulos recibidos
6. Cada request incluye: Authorization: Bearer <token>
```

---

## Variables de entorno

```env
DATABASE_URL=postgresql://user:password@localhost:5432/timecheck
JWT_SECRET=your_secret_key
JWT_EXPIRES_IN=7d
PORT=3000
```

---

## Seeders iniciales

Al inicializar la base de datos se deben crear:

```
roles:
  - { name: "empleado" }
  - { name: "autorizador" }

modules:
  - { key: "registro",       title: "Registro",       sort_order: 1 }
  - { key: "asistencia",     title: "Asistencia",     sort_order: 2 }
  - { key: "reportes",       title: "Reportes",       sort_order: 3 }
  - { key: "perfil",         title: "Perfil",         sort_order: 4 }
  - { key: "notificaciones", title: "Notificaciones", sort_order: 5 }
  - { key: "vacaciones",     title: "Vacaciones",     sort_order: 6 }
  - { key: "indicadores",    title: "Indicadores",    sort_order: 7 }
  - { key: "directorio",     title: "Directorio",     sort_order: 8 }
  - { key: "tareas",         title: "Tareas",         sort_order: 9 }
  - { key: "principios",     title: "Principios",     sort_order: 10 }

role_modules:
  - empleado  → todos excepto indicadores
  - autorizador → todos
```
