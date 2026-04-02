# Beyonnex Anagram Solution

This repository contains:
- `backend`: Spring Boot `4` (Java `21`) REST API with all business logic.
- `frontend`: Angular `19` UI (input + visualization only, backend-driven logic).

# Prerequisites

- Java: `21`
- Gradle: `8.14+` (or `9.x`)
- Node.js: `22+`
- npm: `10+`
- *Optional*: Docker: `24+`

## Features

1. Feature #1 (`POST /api/anagrams/check`)
- Checks whether two texts are anagrams.
- Stores both submitted texts in memory for the current application run.

2. Feature #2 (`GET /api/anagrams/matches?text=...`)
- Returns previously submitted texts that are anagrams of the input text.
- Uses only in-memory data from feature #1 calls in the current run.

## Run Option 1: Local Split Run

1. Install frontend dependencies:
```bash
npm --prefix frontend install
```

2. Run backend:
```bash
gradle -p backend bootRun
```

3. Run frontend:
```bash
npm --prefix frontend start
```

4. Open:
- Frontend: `http://localhost:4200`
- Backend API: `http://localhost:8080/api/anagrams`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Run Option 2: Docker (Single Container)

This project intentionally uses a single multi-stage `Dockerfile`.
The container builds Angular, embeds the built assets into Spring Boot static resources, and runs as one application.

1. Build image:
```bash
docker build -t beyonnex-anagram .
```

2. Run container:
```bash
docker run --rm -p 8080:8080 beyonnex-anagram
```

3. Open:
- App + API (served by Spring Boot): `http://localhost:8080`
- API endpoint examples:
    - `POST http://localhost:8080/api/anagrams/check`
    - `GET http://localhost:8080/api/anagrams/matches?text=listen`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Tests

Backend:
```bash
gradle -p backend test
```

Frontend unit tests (Jest):
```bash
npm --prefix frontend test
```

Frontend e2e tests (Playwright):
- *Please make sure frontend is running before running the e2e tests*
```bash
npm --prefix frontend run test:e2e
```

Frontend lint (ESLint):
```bash
npm --prefix frontend run lint
```

## AI Usage Disclosure

AI tooling was used as an assistant during development to:
- Review and double-check the correctness of the anagram-checking algorithm.
- Validate edge-case handling decisions.
- Sanity-check API.