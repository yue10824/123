# Campus Activity Management System

Spring Boot + Vue front/back separated project for activity publishing, registration, comments, favorites, profile management, data visualization, and optional AI text generation.

## Structure

```text
backend   Spring Boot API
frontend  Vue 3 UI
docs      database, API, teamwork and branch docs
```

## Quick Start

Backend:

```bash
cd backend
mvn spring-boot:run
```

Frontend:

```bash
cd frontend
npm install
npm run dev
```

Default API base URL: `http://localhost:8080/api`.

## Demo Notes

- Default database is H2 in-memory for easy demo.
- MySQL DDL is in `docs/database.sql`.
- Optional AI API is implemented as a mock endpoint by default. Add a real provider key later if needed.

