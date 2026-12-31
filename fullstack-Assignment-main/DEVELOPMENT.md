# Developer Guide

This guide describes the checked-in application source and the quickest way to understand, run, test, and extend it. For the full setup walkthrough, see the [repository README](../README.md).

## What Runs Where

```text
Browser
  ├─ frontend/index.html       public portfolio and forms
  ├─ frontend/admin.html       demo data-entry and inbox page
  └─ frontend/js/api.js        selects API base URL and sends fetch requests
             │ HTTP + JSON
             ▼
Spring Boot application        localhost:8080
  ├─ controller                REST routes and request handling
  ├─ model                     MongoDB documents and Bean Validation
  ├─ repository                Spring Data MongoDB persistence
  ├─ config/WebConfig          allowed browser origins
  └─ exception                 validation and unexpected-error responses
             │
             ▼
MongoDB                        localhost:27017, database "backend"
```

The frontend is static HTML, CSS, and vanilla JavaScript; it has no Node.js build step or package manager. In `frontend/js/api.js`, `localhost` and `127.0.0.1` use `http://localhost:8080`. Other hostnames use the configured hosted API URL in that file. Use a localhost URL when developing against the local backend.

The browser-facing pages are:

| Page | Responsibility |
|---|---|
| `frontend/index.html` | Public project/client content, contact form, and newsletter form |
| `frontend/admin.html` | Demo form to add projects/clients and read contacts/subscribers |
| `frontend/css/style.css` | Shared responsive presentation for both pages |
| `frontend/js/index.js` | Public-page rendering and form submissions |
| `frontend/js/admin.js` | Demo admin data loading and form submissions |
| `frontend/js/api.js` | API URL selection, JSON requests, and short-lived GET caching |

The backend source is under `backend/src/main/java/com/assignment/backend/`. `BackendApplication` is the Spring Boot entry point. Controllers currently depend directly on Spring Data repositories; there is no separate service layer. MongoDB collections are `projects`, `clients`, `contacts`, and `subscribers`.

## Run Locally

From `fullstack-Assignment-main`, start the local database:

```bash
docker compose up -d mongodb
docker compose ps
```

In another terminal, start the API. On macOS/Linux:

```bash
cd fullstack-Assignment-main
set -a
. ./.env.example
set +a
cd backend
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
cd fullstack-Assignment-main
$env:SPRING_DATA_MONGODB_URI = "mongodb://localhost:27017/backend"
$env:PORT = "8080"
$env:APP_CORS_ALLOWED_ORIGINS = "http://localhost:5500,http://127.0.0.1:5500"
cd backend
.\mvnw.cmd spring-boot:run
```

Start the static frontend in a third terminal:

```bash
cd fullstack-Assignment-main/frontend
python -m http.server 5500
```

Open `http://localhost:5500/` or `http://localhost:5500/admin.html`. The admin page is deliberately a demo and has no authentication. Do not expose it or the API with real data.

Useful local checks:

```bash
curl -i http://localhost:8080/projects
curl -i http://localhost:8080/clients
```

Stop the API and frontend with Ctrl+C, then stop MongoDB while keeping its named volume:

```bash
cd fullstack-Assignment-main
docker compose down
```

## Request Data Contracts

The REST API uses JSON. `GET` routes return arrays. `POST` routes accept one object and return the saved object. There are no update/delete routes, pagination, or authentication in this demo.

| Route | Request fields | Validation / behavior |
|---|---|---|
| `POST /projects` | `name`, optional `imageUrl`, optional `description` | `name` required, max 100; `imageUrl` max 2048; `description` max 2000 |
| `POST /clients` | `name`, optional `imageUrl`, optional `description`, optional `designation` | `name` required, max 100; `imageUrl` max 2048; `description` max 2000; `designation` max 100 |
| `POST /contact` | `fullName`, `email`, `mobile`, `city` | All required; name max 100; email must be valid; mobile max 20; city max 100 |
| `POST /subscribe` | `email` | Required and must be valid; trimmed and lowercased before lookup/save; unique MongoDB index |

Example:

```bash
curl -i -X POST http://localhost:8080/projects \
  -H 'Content-Type: application/json' \
  -d '{"name":"Brand refresh","imageUrl":"https://example.com/project.jpg","description":"Sample project"}'
```

Validation errors return HTTP 400 with a response shaped like:

```json
{
  "message": "Please correct the highlighted fields.",
  "fields": {
    "name": "must not be blank"
  }
}
```

Other unexpected server errors return HTTP 500 with a generic message. The API does not currently define a health endpoint; use a collection `GET` such as `/projects` to verify local connectivity.

## Configuration

| Variable | Default | Description |
|---|---|---|
| `SPRING_DATA_MONGODB_URI` | `mongodb://localhost:27017/backend` | MongoDB connection string |
| `PORT` | `8080` | HTTP port for the API |
| `APP_CORS_ALLOWED_ORIGINS` | `http://localhost:5500,http://127.0.0.1:5500` | Comma-separated browser origins allowed by Spring MVC |

CORS controls which browser origins may read responses; it is not authentication or authorization. Keep local settings local and supply production values through the hosting environment, not committed files.

## Tests and Build

Run the backend tests from `backend/`:

```bash
./mvnw test
```

On Windows, run `.\mvnw.cmd test`. The current suite checks that the Spring application context loads and verifies validation for contacts and subscribers. To build the executable JAR:

```bash
./mvnw clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

The build requires Java 17 or newer. Maven dependencies are resolved by the checked-in Maven Wrapper; no system Maven installation is needed.

## Extending the Application

When adding a resource or changing a request shape, keep the layers and both browser pages in sync:

1. Define the MongoDB document and validation annotations in `backend/src/main/java/com/assignment/backend/model/`.
2. Add or update a Spring Data repository in `repository/`.
3. Implement the route in `controller/`; use `@Valid` on request bodies so model constraints are applied.
4. Update the frontend API constant and the relevant form/rendering logic in `frontend/js/`.
5. Add or update focused tests in `backend/src/test/java/`, then run `./mvnw test`.
6. Update the endpoint table and request contract in this guide and the user-facing README if the run workflow changed.

Keep response and input handling consistent with the existing JSON endpoints. Avoid putting database credentials in source or example files.

## Current Boundaries

This is a learning project, not a production-ready application:

- The admin page is publicly reachable and the API has no authentication or authorization. `GET /contact` and `GET /subscribe` expose submitted personal data.
- CORS is not an access-control boundary; non-browser clients can call the API.
- There is no pagination, rate limiting, email delivery, or automated frontend test suite.
- `backend.zip` is a checked-in snapshot, not an input to the current source build.

Do not deploy this configuration with real user data. Before production use, add server-side access control, secure deployment configuration, abuse protections, and an appropriate privacy/data-retention approach.
