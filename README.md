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
- AI copywriting uses DeepSeek when `DEEPSEEK_API_KEY` is configured, and falls back to local demo text when it is not configured.

## DeepSeek AI

PowerShell:

```powershell
$env:DEEPSEEK_API_KEY="your_new_deepseek_api_key"
$env:DEEPSEEK_MODEL="deepseek-v4-flash"
cd backend
mvn spring-boot:run
```

Do not commit API keys into code or documentation.
