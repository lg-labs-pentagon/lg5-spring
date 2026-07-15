---
kind: template
name: tasks-template
version: 0.1.0
description: Atomic, verifiable TASK-NNN list derived from a Plan for LG-93-jackson-3-migration.
---

# Tasks — LG-93-jackson-3-migration

> **Use this template via `/sdd-tasks`.** Generated from
> [`plan.md`](plan.md). Each task is atomic (≤1 day, 1-3 commits),
> references its source REQ-NNN, and has Given/When/Then acceptance
> criteria.
>
> `/sdd-implement <task-id>` consumes one task at a time and updates its
> `Status` field upon successful commit.

## TASK-001 — Initialize Jackson 3 migration configuration
 
- **Status:** `done` (commit `dae4343`; corrected and validated with local version `1.0.0-alpha.lg93.20260715.7`)
 - **References:** REQ-001, ADR-001, Design §7, RULE-014

- **Depends on:** —
- **Modules touched:** `[svc]-infrastructure-config`
- **Skill:** `lg5-spring-overview`
- **Command / Subagent:** `/add-rest-endpoint` (or manually updating `JacksonConfig`)
- **Acceptance:**
  - **Given** Existing `ObjectMapper` beans within `[svc]-infrastructure-config`.
  - **When** `JacksonConfig` is updated to configure Jackson 3 `JsonMapper` with required features.
  - **Then** Application context starts successfully and the configured `ObjectMapper` bean is available.

## TASK-002 — Migrate `[svc]-infrastructure-kafka-producer` to use Jackson 3

- **Status:** `done` (commit `32d004b`; Spring Kafka 4 integration validated in `blank-service`)
- **References:** REQ-001, REQ-002, ADR-001, Design §4, RULE-007
- **Depends on:** TASK-001
- **Modules touched:** `[svc]-infrastructure-kafka-producer`
- **Skill:** `lg5-kafka-avro`
- **Command / Subagent:** (none)
- **Acceptance:**
  - **Given** `ObjectMapper` configured with Jackson 3 in `[svc]-infrastructure-config`.
  - **When** Kafka producer sends an Avro message.
  - **Then** Kafka message is successfully published and conforms to its registered Avro schema.

## TASK-003 — Migrate `[svc]-infrastructure-kafka-consumer` to use Jackson 3

- **Status:** `done` (Spring Kafka 4 batch consumption validated in `blank-service`)
- **References:** REQ-001, REQ-002, ADR-001, Design §4, RULE-007
- **Depends on:** TASK-001
- **Modules touched:** `[svc]-infrastructure-kafka-consumer`
- **Skill:** `lg5-kafka-avro`
- **Command / Subagent:** (none)
- **Acceptance:**
  - **Given** Kafka message produced by a producer using Jackson 3.
  - **When** Consumer reads the Kafka message.
  - **Then** Kafka message is successfully consumed and deserialized using Jackson 3 logic.

## TASK-004 — Migrate `[svc]-infrastructure-api-rest` to use Jackson 3

- **Status:** `done` (commit `e67ee3b`; Boot-managed Jackson 3 HTTP mapper validated in `blank-service`)
- **References:** REQ-001, REQ-002, ADR-001, Design §1, RULE-006
- **Depends on:** TASK-001
- **Modules touched:** `[svc]-infrastructure-api-rest`
- **Skill:** `lg5-api-docs`
- **Command / Subagent:** (none)
- **Acceptance:**
  - **Given** REST controller defined in `[svc]-infrastructure-api-rest`.
  - **When** Request is made to a REST endpoint.
  - **Then** API response is correctly serialized using the Jackson 3 `ObjectMapper`.

## TASK-005 — Update `[svc]-infrastructure-persistence-jpa` and verify compatibility

- **Status:** `done` (Boot 4 Liquibase starter and persisted-data path validated in `blank-service`)
- **References:** REQ-003, ADR-002, Design §5, RULE-008
- **Depends on:** TASK-001
- **Modules touched:** `[svc]-infrastructure-persistence-jpa`
- **Skill:** `lg5-spring-overview`
- **Command / Subagent:** (none)
- **Acceptance:**
  - **Given** Existing JPA entities persisted in the database.
  - **When** Entity is updated and saved using the new Jackson 3 configuration for serialization (if applicable for entity snapshots/caching).
  - **Then** Entity remains readable and fully functional without data loss.

## TASK-006 — Implement Jackson 3 validation tests
 
- **Status:** `done` (commit `2e5c4c6`; corrected to assert Boot-managed Jackson 3 `JsonMapper`)
- **References:** REQ-001, REQ-002, REQ-003
- **Depends on:** TASK-001, TASK-002, TASK-004, TASK-005
- **Modules touched:** `lg5-spring-starter`
- **Skill:** `lg5-spring-overview`
- **Command / Subagent:** `/sdd-implement TASK-006`
- **Acceptance:**
  - **Given** Migration tasks (TASK-001 to TASK-005) completed.
  - **When** Running new validation tests.
  - **Then** Tests confirm `ObjectMapper` is `tools.jackson.databind.ObjectMapper` and serialization works.
  - *Validation evidence is recorded in [`verify-report.md`](verify-report.md).*


## Definition of Done (Tasks)

- [x] Every TASK references ≥1 REQ-NNN.
- [x] Every TASK has Given/When/Then acceptance criteria.
- [x] Every TASK is ≤1 day of work / 1-3 commits.
- [x] Dependencies form a DAG (no cycles) — verify against `plan.md`.
- [x] First TASK is the project skeleton (or smallest precondition).
- [x] Last TASK is "all ATDD scenarios green + zero `must` violations".
- [x] Each TASK names the exact module(s), skill(s), and command(s)/
      subagent(s) it uses.
