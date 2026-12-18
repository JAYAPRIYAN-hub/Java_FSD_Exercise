# Approval Workflow — full-stack project

A complete Stage 5 + Stage 9 approval-workflow application:

- **Backend:** Spring Boot 3.5.7, Java 21, Spring Security, JWT in an HttpOnly cookie, CSRF protection, MongoDB.
- **Frontend:** React 19, Vite, React Router, Axios.
- **Database:** MongoDB 7 with the supplied sample users and requests.
- **Roles:** `USER`, `REVIEWER`, `ADMIN`.
- **Deployment:** Docker Compose; Nginx serves the React app and proxies `/api` to Spring Boot on the same origin.

The frontend source is the 31-file Stage 9 guide. The backend source is the 58-file Stage 5 guide. A small Docker deployment layer has been added around them so the complete application can be started together.

## 1. Requirements

### Easiest option: Docker Desktop

Install Docker Desktop for Windows and wait until it says Docker is running. This project uses Docker Compose to start MongoDB, Spring Boot and the React/Nginx frontend together.

You do **not** need to install Java, Maven, Node.js or MongoDB separately when using Docker Compose.

### Without Docker

For manual development you need:
- Java 21+
- Maven 3.9+
- Node.js 22.12+ and npm
- MongoDB 7 running on `localhost:27017`

## 2. Run the complete project (Windows / VS Code)

1. Extract the ZIP file.
2. Open the extracted `approval-workflow-fullstack` folder in VS Code.
3. Open **Terminal → New Terminal**.
4. Confirm Docker Desktop is running.
5. Run:

```powershell
docker compose up --build -d
```

The first run downloads base images and Maven/npm dependencies, so it may take several minutes.

Open the app:

- Frontend: http://localhost:8088
- Backend Swagger: http://localhost:8088/swagger-ui/index.html
- Backend OpenAPI: http://localhost:8088/v3/api-docs

The React app and API share the same origin through Nginx. This is intentional: the browser can send the HttpOnly `accessToken` cookie and the readable `XSRF-TOKEN` cookie without cross-site cookie configuration.

### Sample logins

All seeded accounts use password `Password@123`.

| Email | Role |
|---|---|
| `admin@approvalflow.test` | ADMIN |
| `ravi.reviewer@approvalflow.test` | REVIEWER |
| `meena.reviewer@approvalflow.test` | REVIEWER |
| `asha@approvalflow.test` | USER |
| `karthik@approvalflow.test` | USER |
| `divya@approvalflow.test` | USER |

The seeded inactive account `suresh@approvalflow.test` is expected to be unable to log in.

## 3. Check whether it is running

In the VS Code terminal:

```powershell
docker compose ps
docker compose logs -f backend
```

To see all logs:

```powershell
docker compose logs -f
```

To stop the application:

```powershell
docker compose down
```

To stop it and **delete the MongoDB volume and all stored data** (only do this if you intentionally want a fresh sample database):

```powershell
docker compose down -v
```

The sample data is automatically imported only when MongoDB first initializes an empty data volume. It is not re-imported every time you restart.

## 4. Run frontend and backend separately (optional)

Start MongoDB first. If you use Docker only for MongoDB:

```powershell
docker compose up -d mongodb
```

Backend, from `backend/`:

```powershell
mvn spring-boot:run
```

Frontend, from `frontend/` in a second terminal:

```powershell
npm install
npm run dev
```

Open http://localhost:5173. Vite proxies `/api` to `http://localhost:8080`.

To create a production frontend bundle:

```powershell
cd frontend
npm install
npm run build
```

The generated static site is in `frontend/dist/`.

## 5. Host it publicly

The simplest reliable deployment for this cookie-authenticated app is a Linux VPS (Ubuntu) with Docker Compose and an HTTPS reverse proxy.

1. Create an Ubuntu VPS and point a domain name to its public IP.
2. Install Docker Engine and the Docker Compose plugin.
3. Upload this whole project folder to the server (Git clone or SFTP).
4. In the project root, create `.env` and set a **new private** JWT secret. Do not publish `.env` or commit it to Git:

```dotenv
COOKIE_SECURE=true
JWT_SECRET=PASTE_A_RANDOM_BASE64_SECRET_HERE
```

Generate a secret on the server with:

```bash
openssl rand -base64 48
```

5. Start the stack:

```bash
docker compose up --build -d
```

6. Put an HTTPS reverse proxy (for example Caddy) in front of port `8088`, and configure your domain to proxy to `127.0.0.1:8088`. Caddy can automatically obtain and renew a TLS certificate when DNS and firewall ports 80/443 are correct.
7. Visit your HTTPS domain and test login, role-specific pages, and workflow actions.

**Important hosting notes**
- Do not expose MongoDB port `27017` publicly. For a public server, remove or firewall the `27017:27017` port mapping in `docker-compose.yml`.
- Keep `COOKIE_SECURE=true` on the public HTTPS deployment. Do not use the local development secret in production.
- Back up the MongoDB volume.
- This project deliberately uses one public origin for both the React UI and `/api`. Hosting the frontend on a different unrelated domain from the API needs additional backend CORS and cross-site cookie configuration; do not simply change the frontend URL and assume cookie login will work.
- Do not use the seeded demo accounts or sample password for a real production service. Create new accounts and change/remove sample data before accepting real users.

## 6. Main features

- Login and registration; JWT remains in an HttpOnly cookie.
- CSRF cookie/header handling for state-changing API calls.
- Role-aware dashboards for USER, REVIEWER and ADMIN.
- Request creation and editing while in draft state.
- Request list with status, priority, category and people filters plus URL-based pagination.
- Request details, history, SLA and decision information.
- Workflow actions: submit, approve, reject, escalate, assign, close, archive and soft-delete (subject to backend rules).
- Admin user list, profile editing and activation/deactivation.
- API error display, field validation, toast messages, loading states and pagination.

## 7. Project layout

```text
approval-workflow-fullstack/
├── backend/                  # Spring Boot API and sample MongoDB data
│   ├── sample-data/
│   ├── src/main/java/
│   ├── src/main/resources/
│   └── Dockerfile
├── frontend/                 # React/Vite application
│   ├── src/
│   ├── Dockerfile
│   └── nginx.conf
├── docker-compose.yml
└── README.md
```

## 8. Troubleshooting

**`docker` is not recognized**  
Install Docker Desktop for Windows, open it, wait for it to finish starting, then close and reopen the VS Code terminal. Verify with `docker --version` and `docker compose version`.

**Port 8088 is already in use**  
Change the left side of the frontend port mapping in `docker-compose.yml`, for example `"8090:80"`, then open `http://localhost:8090`.

**MongoDB data is missing or sample data did not load**  
The init script runs only when MongoDB creates a new data volume. If this is a new practice environment and you are happy to erase its database, run `docker compose down -v` and then `docker compose up --build -d`.

**Login says server unavailable**  
Run `docker compose ps` and `docker compose logs --tail=100 backend`. Make sure MongoDB is healthy and the backend has finished starting.

**Do not claim a successful build until it has actually been run.** A successful Docker build is shown by `docker compose up --build -d` finishing without errors; a running app is confirmed by `docker compose ps` showing the services as running and by successful login/workflow tests in the browser.
