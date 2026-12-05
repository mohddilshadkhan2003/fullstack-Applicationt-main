# Fullstack Portfolio & Agency Website

A beginner-friendly portfolio and agency website built with a Java 17 / Spring Boot REST API, MongoDB, and a simple HTML, CSS, and JavaScript frontend. Visitors can view projects and clients, send contact enquiries, and subscribe to the newsletter. The admin page is a demo and is **not protected by login**.

## Project layout

```text
fullstack-Assignment-main/
  backend/       Spring Boot API and its tests
  frontend/      Public site and demo admin page
  docker-compose.yml  Local MongoDB for development
  .env.example        Example local settings (no secrets)
```

## What you need

- Java 17 or newer
- Docker Desktop (or Docker Engine with Compose), for local MongoDB
- Python 3, to serve the frontend

## Run the project

Open a terminal in this directory (`fullstack-Assignment-main`).

### 1. Start MongoDB

```bash
docker compose up -d mongodb
```

To stop MongoDB later, run `docker compose down`. Add `-v` only if you also want to delete its saved local data.

### 2. Start the backend

The backend reads `SPRING_DATA_MONGODB_URI` and `APP_CORS_ALLOWED_ORIGINS` from the environment. The defaults in `application.properties` work for local development. To use the example settings on macOS/Linux:

```bash
set -a
. ./.env.example
set +a
cd backend
./mvnw spring-boot:run
```

On Windows PowerShell, from this directory run:

```powershell
$env:SPRING_DATA_MONGODB_URI = "mongodb://localhost:27017/backend"
$env:APP_CORS_ALLOWED_ORIGINS = "http://localhost:5500,http://127.0.0.1:5500"
cd backend
.\mvnw.cmd spring-boot:run
```

The API runs at `http://localhost:8080` by default.

### 3. Serve the frontend

Open a second terminal in this directory:

```bash
cd frontend
python -m http.server 5500
```

Open `http://localhost:5500/` for the public site or `http://localhost:5500/admin.html` for the demo dashboard.

## Run backend tests

From the `backend` directory:

```bash
./mvnw test
```

On Windows, use ` .\mvnw.cmd test` (without the leading space).

## API routes

| Method | Route | Purpose |
| --- | --- | --- |
| `GET` / `POST` | `/projects` | View or add projects |
| `GET` / `POST` | `/clients` | View or add clients |
| `GET` / `POST` | `/contact` | View or submit contact enquiries |
| `GET` / `POST` | `/subscribe` | View or add newsletter subscribers |

## Important security note

This is a learning/demo project. The admin dashboard and data-list API routes do not have authentication. Do not deploy them with real private data until you add server-side login and authorization. Keep real credentials out of source control, use HTTPS in production, and restrict CORS to your deployed frontend origin.
