# TimeCheck — Diagrama Relacional

```mermaid
erDiagram

    users {
        uuid id PK
        varchar name
        varchar email
        varchar password_hash
        varchar employee_id
        uuid department_id FK
        varchar position
        varchar profile_picture
        boolean is_active
        timestamp created_at
    }

    departments {
        uuid id PK
        varchar name
        uuid manager_id FK
    }

    roles {
        uuid id PK
        varchar name
    }

    user_roles {
        uuid user_id FK
        uuid role_id FK
    }

    modules {
        uuid id PK
        varchar key
        varchar title
        varchar icon
        varchar description
        boolean is_active
        int sort_order
    }

    role_modules {
        uuid role_id FK
        uuid module_id FK
        boolean can_view
    }

    attendance {
        uuid id PK
        uuid user_id FK
        date date
        timestamp check_in
        timestamp check_out
        enum type
        decimal location_lat
        decimal location_lng
        timestamp created_at
    }

    schedules {
        uuid id PK
        uuid user_id FK
        enum day_of_week
        time check_in_time
        time check_out_time
        int tolerance_minutes
    }

    vacation_requests {
        uuid id PK
        uuid user_id FK
        uuid approver_id FK
        date start_date
        date end_date
        enum status
        text notes
        timestamp responded_at
        timestamp created_at
    }

    notifications {
        uuid id PK
        uuid user_id FK
        varchar title
        text message
        enum type
        boolean is_read
        timestamp created_at
    }

    tasks {
        uuid id PK
        uuid user_id FK
        varchar title
        text description
        boolean is_done
        date due_date
        timestamp created_at
    }

    principles {
        uuid id PK
        varchar title
        text description
        varchar icon
        int sort_order
    }

    %% Relaciones

    users ||--o{ user_roles : "tiene"
    roles ||--o{ user_roles : "asignado a"

    roles ||--o{ role_modules : "accede a"
    modules ||--o{ role_modules : "visible en"

    departments ||--o{ users : "pertenece a"
    users ||--o| departments : "dirige"

    users ||--o{ attendance : "registra"
    users ||--o{ schedules : "tiene"

    users ||--o{ vacation_requests : "solicita"
    users ||--o{ vacation_requests : "autoriza"

    users ||--o{ notifications : "recibe"
    users ||--o{ tasks : "tiene"
```
