# Enterprise Employee Management System (Unified Full-Stack Project)

This repository combines the **Spring Boot 3 Backend** (`FSD-COMPC`) and **Angular 19 Frontend** (`FSD-COMPC-Angular`) into a single integrated full-stack application.

**Repository**: https://github.com/MANAV0060/Employee-management.git

## Folder Structure

```text
Employee management/
├── backend/
│   ├── Employee_Management/        # Spring Boot 3.5 + Spring Security + JWT + JPA
│   │   ├── src/main/java/com/FSD/
│   │   │   ├── Config/             # Auto schema + seed initializer (db_schema.sql)
│   │   │   ├── Controller/         # REST APIs (/api/*) + SPA route forwarder
│   │   │   ├── Entity/             # 23 JPA entities
│   │   │   ├── Repository/         # Spring Data JPA repositories
│   │   │   └── Security/           # JWT filter, BCrypt seeder, SecurityConfig
│   │   └── src/main/resources/
│   │       ├── static/             # Built Angular frontend bundle (served by Spring Boot)
│   │       ├── db_schema.sql       # Full 23-table schema & initial seed data
│   │       ├── application.properties          # Default: Embedded H2 (PostgreSQL mode)
│   │       └── application-postgres.properties # Optional: Local PostgreSQL 17 profile
│   └── db_schema.sql
├── frontend/                       # Angular 19 client (proxies /api -> localhost:8080 in dev)
├── package.json                    # Unified build & run scripts
├── start.ps1                       # One-command build + launch script (Windows PowerShell)
└── README.md
```

## Run as One Application (Recommended)

From the root folder (`d:\Employee management`):

```powershell
./start.ps1
```

Or via npm:

```powershell
npm start
```

What this does:
1. Builds the Angular frontend (`frontend/`) and copies the production bundle into `backend/Employee_Management/src/main/resources/static/`.
2. Starts the Spring Boot server on **http://localhost:8080**.
3. On first startup, `DatabaseSchemaInitializer` creates all 23 tables and seeds the initial data from `db_schema.sql`, and `PasswordHashSeeder` automatically BCrypt-hashes the seeded passwords.

Open **http://localhost:8080** in your browser!
- Swagger API Docs: **http://localhost:8080/swagger-ui.html**
- H2 Database Console: **http://localhost:8080/h2-console** (JDBC URL: `jdbc:h2:file:./data/emsdb`, user: `sa`, empty password)

## Seeded Login Credentials

- **Admin**: `alice@company.com` / `admin123`
- **Employee**: `bob@company.com` / `password123` (all other seeded employees also use `password123`)

## Optional: Development Mode (Hot Reload)

If you want Angular live reload on port `4200` while connected to the backend on `8080`:
1. Start backend: `npm run start:backend`
2. Start frontend: `npm run start:frontend` (`proxy.conf.json` forwards `/api/*` to `http://localhost:8080`)

## Optional: Use Local PostgreSQL Instead of Embedded H2

1. Create database `employee_management` in PostgreSQL and update the password in `backend/Employee_Management/src/main/resources/application-postgres.properties`.
2. Run backend with `--spring.profiles.active=postgres`.
