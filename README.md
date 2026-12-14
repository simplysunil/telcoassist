# TelcoAssist

An AI-powered telecom customer assistant, built step by step as the portfolio project of a 26-week path from developer to solution architect.

**Current state (Week 1):** Spring Boot 4.1 REST API for a mobile plan catalog, with validation, standard error responses, health probes and tests.

**Target (Week 26):** Spring AI assistant with RAG, tool calling and MCP; event-driven ordering on Kafka; deployed on AWS EKS with Terraform; observable and secured; aligned with TM Forum Open APIs.

## Run it

Requires Java 21. The Maven wrapper downloads Maven on first use.

```powershell
.\mvnw.cmd verify             # build + run all tests
.\mvnw.cmd spring-boot:run    # start on http://localhost:8080
```

## API

| Method | Path | Description |
| --- | --- | --- |
| GET | `/api/v1/plans` | List plans, cheapest first. Optional filters: `type` (PREPAID, POSTPAID), `maxPrice` |
| GET | `/api/v1/plans/{id}` | One plan; 404 Problem Details JSON if unknown |
| GET | `/actuator/health` | Health, with liveness and readiness probes |

Example: `http://localhost:8080/api/v1/plans?type=PREPAID&maxPrice=300`

## Structure

```
src/main/java/com/telcoassist/
  catalog/   plan catalog feature: model, repository port, service, controller
  common/    cross-cutting: error handling
docs/
  adr/       architecture decision records
  learning/  weekly study guides
```

## Architecture decisions

- [ADR-0001](docs/adr/0001-record-architecture-decisions.md): Record architecture decisions
- [ADR-0002](docs/adr/0002-package-by-feature.md): Organize code by feature, not by layer

## Roadmap

| Weeks | Adds |
| --- | --- |
| 2–3 | Spring AI chat, customer-care bot |
| 4 | RAG with pgvector |
| 5–6 | Tool calling, MCP server, evals, guardrails |
| 7 | Docker Compose |
| 9–16 | AWS, Kubernetes (EKS), Terraform, CI/CD |
| 19–22 | Kafka ordering saga, OpenTelemetry, OAuth2 |
| 23 | TM Forum TMF620 / TMF622 alignment |
