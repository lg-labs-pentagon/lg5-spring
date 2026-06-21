# Plan — LG-93-jackson-3-migration

## 1. Summary
This plan outlines the migration of the internal data-handling mechanism to Jackson 3, ensuring compliance with mandated platform standards.

## 2. Module map (based on RULE-004)
- `[svc]-domain-core`
- `[svc]-application-service`
- `[svc]-infrastructure-persistence-jpa`
- `[svc]-infrastructure-kafka-producer`
- `[svc]-infrastructure-kafka-consumer`
- `[svc]-infrastructure-api-rest`
- `[svc]-infrastructure-config`
- `[svc]-acceptance-tests`

## 3. Module ↔ Requirement matrix

| Module | REQ coverage |
| ------------------------- | ------------------------ |
| `[svc]-domain-core` | REQ-003 |
| `[svc]-application-service` | REQ-001 |
| `[svc]-infrastructure-kafka-producer` | REQ-001, REQ-002 |
| `[svc]-infrastructure-kafka-consumer` | REQ-001, REQ-002 |
| `[svc]-infrastructure-api-rest` | REQ-001, REQ-002 |

## 4. ADR Index
- `adr/ADR-001-jackson-3-migration-strategy.md`
- `adr/ADR-002-persistence-compatibility-guarantee.md`

## 5. Cross-cutting concerns
- **Serialization Configuration:** Global update to Jackson 3 `ObjectMapper` across all infrastructure modules.
- **Persistence:** Ensuring JPA entity serialization remains stable.
- **Kafka:** Ensuring Avro producers and consumers utilize updated serialization logic compatible with existing topic contents.

## 6. Risks
- Potential for silent failures in deserialization for edge-case persisted data.
- Performance regressions due to subtle differences in Jackson 3 processing overhead.
- No fallback strategy, increasing risk of production impact if migration is incomplete.

## 7. Definition of Done (Plan)
- [x] Module map mirrors RULE-004.
- [x] Every REQ-NNN is covered by ≥1 module.
- [x] Every ADR addresses a fork-in-the-road.
- [x] Constitutional impact section filled for every ADR.
- [x] Cross-cutting concerns listed.
- [x] Risks re-stated from PRD §8.
- [x] Definition-of-Done checklist completed.
