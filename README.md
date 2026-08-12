# Taskflow

A small full-stack task management app for learning and experimentation.

## Structure

- `backend/` — Java 21 + Spring Boot + Gradle REST API (in-memory storage)
- `frontend/` — React + TypeScript + Vite one-page UI

## Prerequisites

- Java 21
- Node.js 18+

## Run both (one command)

```bash
./start.sh
```

That starts the API on [http://localhost:8080](http://localhost:8080) and the UI on [http://localhost:5173](http://localhost:5173). Ctrl+C stops both.

## Backend

```bash
cd backend
./gradlew bootRun
```

API runs at [http://localhost:8080](http://localhost:8080).

### Endpoints

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/tasks` | Create a task (`{ "name": "..." }`) |
| `GET` | `/tasks` | List all tasks |
| `GET` | `/tasks/{id}` | Get one task |
| `PUT` | `/tasks/{id}/status` | Update status (`{ "status": "RUNNING" }`) |
| `GET` | `/actuator/health` | Health check |

Statuses: `PENDING`, `RUNNING`, `COMPLETED`, `FAILED`

### Tests

```bash
cd backend
./gradlew test
```

## Frontend

```bash
cd frontend
npm install
npm run dev
```

UI runs at [http://localhost:5173](http://localhost:5173) and proxies API calls to the backend.
