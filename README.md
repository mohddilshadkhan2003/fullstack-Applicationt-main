# Full-Stack Portfolio & Agency Website

A small, end-to-end portfolio and agency website built to demonstrate a browser-based frontend, a Java REST API, and MongoDB working together. The repository is suitable for learning and interview walkthroughs; it is not a production-ready admin system.

For the developer-oriented architecture map, API contracts, and extension workflow, see [`fullstack-Assignment-main/DEVELOPMENT.md`](fullstack-Assignment-main/DEVELOPMENT.md).

## What This Project Does

This project is a complete sample website with two main parts:

- **Visitor website** — people can view projects and happy clients, send an enquiry, and subscribe to a newsletter.
- **Admin/demo dashboard** — an administrator can add projects and clients and view submitted contacts and subscriptions.

The project is built to show how a website can use:

- HTML, CSS, and JavaScript for the design and browser experience
- Java and Spring Boot for the server-side application
- MongoDB for saving information
- Docker for running MongoDB easily

> [!NOTE]
> This is a learning and demonstration project. The demo admin page has no login or password protection. Do not use real private data or publish the demo without adding authentication and authorization.

## Screens and Features

### Public Website

- Agency introduction and services
- Project showcase
- Client testimonial and profile section
- Contact/enquiry form
- Newsletter subscription form

### Demo Admin Page

- Add a project
- Add a client
- View contact enquiries
- View newsletter subscribers

Open:

- Public website: `http://localhost:5500/`
- Admin/demo page: `http://localhost:5500/admin.html`
- Backend/API: `http://localhost:8080`

## Technology Summary

| Technology | Purpose |
|---|---|
| Java 17 | Runs the backend application |
| Spring Boot | Creates the REST API |
| MongoDB | Stores projects, clients, contacts, and subscribers |
| HTML | Defines the page structure |
| CSS | Defines colors, layout, and styling |
| JavaScript | Handles forms and communication with the backend |
| Maven | Builds and runs the Java backend |
| Docker Compose | Starts the local MongoDB database |

## Project Structure

```text
fullstack-Applicationt-main/
├── README.md
└── fullstack-Assignment-main/
    ├── backend/                 Java + Spring Boot REST API
    │   ├── src/main/java/       Backend source code
    │   ├── src/main/resources/  Backend configuration
    │   └── pom.xml              Java dependencies
    ├── frontend/                Website shown in the browser
    │   ├── index.html           Public website
    │   ├── admin.html           Demo admin page
    │   ├── css/                 Website styles
    │   └── js/                  Website behavior and API calls
    ├── DEVELOPMENT.md           Architecture, API contract, and contributor guide
    ├── backend.zip              Packaged snapshot; not used by the build
    ├── docker-compose.yml       Starts MongoDB
    └── .env.example             Example environment settings
```

The runnable source is in `backend/` and `frontend/`. The checked-in `backend.zip` is a separate historical snapshot; Maven builds the directory source and does not read the archive.

## Requirements

Install the following before running the project:

1. **Java 17 or newer** — required by the backend
2. **Docker Desktop** — starts MongoDB on Windows, macOS, and supported Linux systems
3. **Python 3** — starts a small local web server for the frontend
4. **A modern web browser** — such as Chrome, Edge, Firefox, or Safari

A GitHub account is not required to run the project after it has been downloaded.

## Check That Software Is Installed

Open a terminal or Command Prompt and run:

```bash
java -version
docker --version
python --version
```

Docker Compose is included with Docker Desktop. On older Docker installations, `docker-compose --version` may use the hyphenated command instead.

## Download the Project

### Option 1: Using Git

```bash
git clone https://github.com/mohddilshadkhan2003/fullstack-Applicationt-main.git
cd fullstack-Applicationt-main/fullstack-Assignment-main
```

### Option 2: Download a ZIP File

1. Open the GitHub repository.
2. Select **Code** → **Download ZIP**.
3. Extract the ZIP file.
4. Open a terminal inside the extracted `fullstack-Assignment-main` folder.

Do not confuse the outer repository folder with the inner `fullstack-Assignment-main` folder. Run the setup commands from the **inner folder**.

## Start the Project with Docker

### 1. Start MongoDB

From `fullstack-Assignment-main`, run:

```bash
docker compose up -d mongodb
```

This downloads MongoDB if necessary and starts it in the background.

Check the status:

```bash
docker compose ps
```

The `mongodb` service should be running and healthy.

### 2. Start the Backend

Open a second terminal in `fullstack-Assignment-main`.

#### macOS or Linux

```bash
set -a
. ./.env.example
set +a
cd backend
./mvnw spring-boot:run
```

#### Windows PowerShell

```powershell
$env:SPRING_DATA_MONGODB_URI = "mongodb://localhost:27017/backend"
$env:PORT = "8080"
$env:APP_CORS_ALLOWED_ORIGINS = "http://localhost:5500,http://127.0.0.1:5500"
cd backend
.\mvnw.cmd spring-boot:run
```

The backend normally starts on `http://localhost:8080`.

To stop the backend, press **Ctrl+C** in the backend terminal.

### 3. Start the Frontend

Open a third terminal inside `fullstack-Assignment-main`.

```bash
cd frontend
python -m http.server 5500
```

Keep this terminal open. The website is now available at:

- Public website: http://localhost:5500/
- Demo admin: http://localhost:5500/admin.html

> [!IMPORTANT]
> Do not open `frontend/index.html` by double-clicking it while testing locally. Serving it through Python ensures the browser requests the JavaScript files correctly.

## Stop the Project

Stop each terminal process with **Ctrl+C**.

Stop MongoDB while keeping its saved data:

```bash
docker compose down
```

To remove both MongoDB and all locally stored database data:

```bash
docker compose down -v
```

> [!WARNING]
> The `-v` option permanently deletes local database information.

## Running the Backend as a JAR

From `fullstack-Assignment-main/backend`:

```bash
./mvnw clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

On Windows:

```powershell
.\mvnw.cmd clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

## Run Tests

Tests verify that the Spring Boot application starts and that model validation rules work.

From `fullstack-Assignment-main/backend`:

```bash
./mvnw test
```

Windows:

```powershell
.\mvnw.cmd test
```

## Configuration

The backend reads these environment variables:

| Variable | Default for local use | Purpose |
|---|---|---|
| `SPRING_DATA_MONGODB_URI` | `mongodb://localhost:27017/backend` | Where the backend finds MongoDB |
| `PORT` | `8080` | Port used by the backend |
| `APP_CORS_ALLOWED_ORIGINS` | `http://localhost:5500,http://127.0.0.1:5500` | Browser addresses allowed to call the API |

The sample values are in `fullstack-Assignment-main/.env.example`. They are safe for local development only.

## API Endpoints

The backend provides these routes. All successful responses are JSON; validation failures return HTTP 400 with a `message` and a `fields` object.

| Method | URL | Purpose |
|---|---|---|
| `GET` | `/projects` | Get all projects |
| `POST` | `/projects` | Add a project |
| `GET` | `/clients` | Get all clients |
| `POST` | `/clients` | Add a client |
| `GET` | `/contact` | Get all contact enquiries |
| `POST` | `/contact` | Submit a contact enquiry |
| `GET` | `/subscribe` | Get all newsletter subscribers |
| `POST` | `/subscribe` | Add an email subscriber |

For example, open `http://localhost:8080/projects` in a browser to view project data.

Example project request body:

```json
{
  "name": "Brand refresh",
  "imageUrl": "https://example.com/project.jpg",
  "description": "A sample project description."
}
```

Example contact request body:

```json
{
  "fullName": "Jamie Example",
  "email": "jamie@example.com",
  "mobile": "1234567890",
  "city": "London"
}
```

`POST /clients` accepts `name` (required), `imageUrl`, `description`, and `designation`. `POST /subscribe` accepts `email` (required and valid); emails are trimmed and lowercased before storage, and repeat subscriptions return the existing record. The field limits and all request shapes are documented in the [developer guide](fullstack-Assignment-main/DEVELOPMENT.md#request-data-contracts).

## How the Pieces Work Together

```text
Browser (HTML/CSS/JavaScript)
            │
            │ HTTP requests
            ▼
Spring Boot API (Java)
            │
            │ MongoDB commands
            ▼
MongoDB database
```

When someone submits a form:

1. JavaScript collects the form values.
2. The browser sends the values to the Spring Boot API.
3. The API validates and saves the values.
4. MongoDB stores the values.
5. The admin page reads them back through the API.

## Common Problems

### `docker compose` does not work

- Confirm Docker Desktop is running.
- Restart Docker Desktop and try again.
- If you have an older Docker installation, try `docker-compose up -d mongodb`.

### MongoDB is not starting

```bash
docker compose ps
docker compose logs mongodb
```

Make sure port `27017` is not already used by another MongoDB installation.

### The website says projects or clients are unavailable

Check that:

1. MongoDB is running.
2. The backend is running at `http://localhost:8080`.
3. The frontend is served at `http://localhost:5500`.
4. Your browser has no blocked CORS or network request.

### Java does not run

Verify Java with:

```bash
java -version
```

Install Java 17 or a newer compatible version and reopen the terminal.

### Windows says `mvnw.cmd` is not recognized

Make sure the terminal is inside `fullstack-Assignment-main/backend`, then run:

```powershell
.\mvnw.cmd spring-boot:run
```

### Port 8080 or 5500 is already in use

Stop the application that is using the port. To use another backend port:

```bash
set PORT=9090
```

On macOS or Linux:

```bash
export PORT=9090
```

If the backend port changes, update the local frontend API address in `frontend/js/api.js`.

## Security Limitations

Before using this project with real users or real data:

- Add login and role-based authorization to the admin page.
- Protect write APIs and sensitive read APIs.
- Do not expose the local unauthenticated MongoDB container to the internet.
- Use environment variables or a secret manager for production credentials.
- Use HTTPS in production.
- Add server-side validation, rate limiting, and secure form handling.

## License

No license file is currently included. Adding a license is recommended before anyone else is allowed to reuse or redistribute this project.

## Repository

https://github.com/mohddilshadkhan2003/fullstack-Applicationt-main
