# ADR-0002: Organize code by feature, not by layer

- **Status:** Accepted
- **Date:** 2026-12-15

## Context

Spring Boot projects are often organized by technical layer (`controller/`, `service/`, `repository/`). TelcoAssist will grow several business capabilities: catalog, ordering, customer care (AI assistant) and trouble tickets. Some may later become separate services (Weeks 19–20).

## Decision

Organize packages by business capability: `com.telcoassist.catalog`, later `ordering`, `assistant` and so on. Each feature package holds its own controller, service, repository and model. Implementation classes such as `InMemoryPlanRepository` stay package-private, so other features can only use the public API (`PlanService`).

## Options considered

1. **Package by feature** (chosen): high cohesion; boundaries map to domain-driven design bounded contexts, so extracting a microservice later is a matter of moving one package.
2. Package by layer: familiar, but one change touches many packages, and nothing stops cross-feature coupling.

## Consequences

- Adding a feature means adding a package, not editing five.
- Cross-cutting code (error handling, config) lives in `common`; keep it small.
- In Week 20, consider Spring Modulith to verify these boundaries automatically in tests.
