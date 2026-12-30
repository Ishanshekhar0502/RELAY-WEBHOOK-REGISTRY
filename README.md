# Relay — Webhook Registry & Delivery Platform

A developer-facing webhook platform for registering endpoints, accepting events, delivering them asynchronously, and inspecting delivery outcomes.

## What Relay is

Applications send events to Relay. Relay stores each event, schedules delivery to registered HTTP endpoints, records every attempt, and provides retry/replay visibility.

**Initial product workflow**
1. Create a project and register a webhook endpoint.
2. Send an event to Relay's ingestion API.
3. Relay accepts and persists the event.
4. A background delivery worker sends the event to the endpoint.
5. Delivery attempts, response codes, and outcomes are visible in the dashboard/API.
6. Failed deliveries can be retried or replayed.

## Repository layout

```text
.
├── backend/                 # Java 21 + Spring Boot API
├── frontend/                # Next.js dashboard shell
├── infra/                   # Local dependencies (PostgreSQL, Kafka-compatible broker)
├── docs/                    # Product and architecture notes
├── .github/workflows/       # CI
├── .editorconfig
├── .gitignore
└── docker-compose.yml
```

## Prerequisites

- Java 21
- Maven 3.9+
- Node.js 20+
- npm
- Docker Desktop / Docker Engine with Compose

## Run local infrastructure

From the repository root:

```bash
docker compose up -d
docker compose ps
```

Services:
- PostgreSQL: `localhost:5432`
- Redpanda (Kafka API): `localhost:9092`
- Redpanda Console: `http://localhost:8080`

Local development credentials are intentionally simple and must not be reused outside local development.

## Run backend

```bash
cd backend
mvn spring-boot:run
```

Backend:
- API base: `http://localhost:8081/api`
- Health: `http://localhost:8081/actuator/health`

## Run frontend

```bash
cd frontend
npm install
npm run dev
```

Dashboard shell: `http://localhost:3000`

## Run tests

```bash
cd backend
mvn test
```

## Current foundation

This is the initial project scaffold. It includes:
- Spring Boot application and a basic health endpoint
- PostgreSQL and Kafka-compatible local infrastructure
- Next.js dashboard shell
- Initial product and architecture documentation
- CI workflow for backend tests

Business workflows (projects, endpoints, event ingestion, delivery workers, retries and replay) will be implemented incrementally with tests and architecture decisions.

## Engineering principles

- Persist before acknowledging event ingestion.
- Make delivery at-least-once; do not promise exactly-once HTTP delivery.
- Use stable event and delivery identifiers.
- Design consumers and delivery attempts to be idempotent where possible.
- Make retries bounded and observable.
- Keep API, application, domain, and infrastructure concerns separated.
- Document important trade-offs in `docs/adr/`.

## License

TBD.
