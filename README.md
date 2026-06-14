# Campus Activity Management System

Spring Boot + Vue front/back separated project for activity publishing, registration, comments, favorites, profile management, data visualization, and optional AI text generation.

## Structure

```text
backend   Spring Boot API
frontend  Vue 3 UI
docs      database, API, teamwork and branch docs
```

## Quick Start

Create MySQL database first:

```sql
CREATE DATABASE activity_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Optional demo data:

```bash
mysql -u root -p activity_system < docs/demo-data.sql
```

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

- Default database is MySQL. DDL is in `docs/database.sql`.
- Default connection: `jdbc:mysql://localhost:3306/activity_system`, user `root`, password `123456`.
- You can override it with `MYSQL_URL`, `MYSQL_USERNAME`, and `MYSQL_PASSWORD`.
- AI copywriting uses DeepSeek when `DEEPSEEK_API_KEY` is configured, and falls back to local demo text when it is not configured.

## MySQL Config

PowerShell:

```powershell
$env:MYSQL_URL="jdbc:mysql://localhost:3306/activity_system?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai&useSSL=false&allowPublicKeyRetrieval=true"
$env:MYSQL_USERNAME="root"
$env:MYSQL_PASSWORD="your_mysql_password"
cd backend
mvn spring-boot:run
```

## DeepSeek AI

PowerShell:

```powershell
$env:DEEPSEEK_API_KEY="your_new_deepseek_api_key"
$env:DEEPSEEK_MODEL="deepseek-v4-flash"
cd backend
mvn spring-boot:run
```

Do not commit API keys into code or documentation.
