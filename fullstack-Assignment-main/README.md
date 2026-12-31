# Fullstack Portfolio & Agency Website

A Java 17 / Spring Boot REST API and vanilla JavaScript website for showing projects and clients, receiving contact enquiries, and collecting newsletter subscriptions. The admin page is included as a learning demo; it does not have login or access control.

For the component map, request field rules, local development details, and guidance for extending the code, see the [developer guide](DEVELOPMENT.md). For the complete beginner setup, see the [repository README](../README.md).

## Stack

- Java 17 and Spring Boot 4.0.1
- Spring Data MongoDB
- HTML, CSS, and vanilla JavaScript
- Maven Wrapper

## Quick start

See the [repository README](../README.md) for prerequisites, MongoDB setup, run commands, and the security note. In short, from this directory:

```bash
docker compose up -d mongodb
cd backend
./mvnw spring-boot:run
```

In another terminal, serve the frontend:

```bash
cd frontend
python -m http.server 5500
```

The API is at `http://localhost:8080`; the website is at `http://localhost:5500`.

## Run tests

From `backend/`:

```bash
./mvnw test
```

On Windows, use `./mvnw.cmd` instead of `./mvnw`.

## Configuration

| Variable | Local default | What it controls |
| --- | --- | --- |
| `SPRING_DATA_MONGODB_URI` | `mongodb://localhost:27017/backend` | MongoDB connection |
| `PORT` | `8080` | API listening port |
| `APP_CORS_ALLOWED_ORIGINS` | `http://localhost:5500,http://127.0.0.1:5500` | Frontend origins allowed to call the API |

The `.env.example` file shows these development values. It is safe to copy for local use, but never put passwords or production secrets in a committed example file.

## API routes

| Method | Route | Purpose |
| --- | --- | --- |
| `GET` / `POST` | `/projects` | List or add projects |
| `GET` / `POST` | `/clients` | List or add clients |
| `GET` / `POST` | `/contact` | List or submit enquiries |
| `GET` / `POST` | `/subscribe` | List or add subscribers |

## Demo security warning

The admin page and its APIs are not protected by authentication. Do not use this demo with real private data or expose it publicly before adding server-side authentication and authorization.
