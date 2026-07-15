---
kind: design
name: design
version: 0.1.0
---

# Design — LG-93-jackson-3-migration

Anchor: [`plan.md`](plan.md), [`adr/`](adr/), [`data-model.md`](data-model.md).

## 1. Scope and boundaries

- **In design**: Migration of internal data transformation to Jackson 3 in modules: `[svc]-application-service`, `[svc]-infrastructure-api-rest`, `[svc]-infrastructure-kafka-producer`, `[svc]-infrastructure-kafka-consumer`, `[svc]-infrastructure-config`.
- **Out of design**: Business logic changes, public API contract modifications.

## 2. Domain model (sketch)

- Skipped — _(reason: This feature is an infrastructure modernization of serialization mechanisms and does not introduce new aggregates or domain models.)_

## 3. REST contracts (RULE-006)

- Skipped — _(reason: The feature focuses on internal serialization mechanisms and does not change existing REST contracts.)_

## 4. Kafka contracts (RULE-007, RULE-010)

Jackson 3 `ObjectMapper` will be configured in `[svc]-infrastructure-config` and used by producers/consumers.

| Topic | Direction | Avro schema | Key | Partitions | Consumer group | Batch |
|-------|-----------|-------------|-----|-----------:|----------------|------:|
| All topics | in/out | Existing | N/A | N/A | N/A | N/A |

We ensure compatibility by configuring the `ObjectMapper` to handle legacy formats.

## 5. Persistence model (RULE-008)

JPA entities rely on serialization for snapshots (if any) or potentially for caching.

| Entity | Table | Module | Key migration | Notes |
|--------|-------|--------|---------------|-------|
| All entities | N/A | `[svc]-infrastructure-persistence-jpa` | N/A | Ensure `ObjectMapper` preserves behavior. |

## 6. Saga design (RULE-009)

- Skipped — _(reason: This infrastructure modernization does not affect saga definitions.)_

## 7. Configuration (RULE-014)

```yaml
[svc]-service:
  jackson:
    enabled: true        # Jackson 3 migration status
```

Example configuration class:

```java
@Configuration
public class JacksonConfig {
    @Bean
    public ObjectMapper objectMapper() {
        return JsonMapper.builder()
                .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES)
                .build();
    }
}
```

| Property | Default | Required | Profile | Scope |
|----------|---------|---------:|---------|-------|
| `[svc]-service.jackson.enabled` | `true` | yes | `all` | Config |

## 8. Module dependency graph

```
[svc]-api ──► [svc]-application-service ──► [svc]-domain-core
                       │                            ▲
                       ▼                            │
                [svc]-data-access ─────────────────-┘
                       ▲
[svc]-message-core ────┘
        ▲
[svc]-message-model
```
Dependency graph remains unchanged (acyclic).

## 9. Test design (guidance for `/sdd-tasks`)

| REQ | Test type | Lives in | Asserts |
|-----|-----------|----------|---------|
| REQ-001 | unit (JUnit) | `[svc]-infrastructure-config/src/test/...` | ObjectMapper configured correctly |
| REQ-002 | IT (`Lg5TestBoot`) | `[svc]-infrastructure-kafka-producer/src/test/...` | No throughput degradation |
| REQ-003 | ATDD (Cucumber) | `[svc]-acceptance-test/.../features/...` | Existing data remains readable |

## 10. Skipped sections (with justification)

- §2 — _(reason: Does not introduce new aggregates.)_
- §3 — _(reason: Internal serialization focus.)_
- §6 — _(reason: Does not affect saga definitions.)_

## 11. Open questions

- None.

## Definition of Done (Design)

- [x] Every REQ-NNN from the PRD maps to ≥1 section (model/REST/Kafka/...).
- [x] Every section either has content or appears in §10 with justification.
- [x] All constitutional rules touched are cited by stable RULE-ID.
- [x] All DTOs are records (RULE-015); all production classes are final-ready.
- [x] All Kafka payloads have an Avro schema referenced (RULE-007).
- [x] Every event-emitting aggregate has an outbox entry referenced (RULE-008).
- [x] Every `SagaStep<T>` (if any) has process + rollback semantics defined (RULE-009).
- [x] Module dependency graph has no cycles and matches RULE-004.
- [x] Configuration uses canonical prefixes (RULE-014).
- [x] Test design maps every REQ-NNN to a concrete test home.
- [x] Open questions explicitly listed (or "none").
- [x] [`data-model.md`](data-model.md) cross-references resolved.
