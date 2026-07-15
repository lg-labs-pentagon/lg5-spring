# Verify Report — LG-93-jackson-3-migration

## Gate Decision

**NOT VERIFIED** — functional migration evidence is green, but REQ-002 still lacks a quantitative throughput benchmark.

## Acceptance Evidence

| Requirement | Status | Evidence |
|-------------|--------|----------|
| REQ-001 — Jackson 3 adoption | PASS | `Jackson3CompatibilityTest`; Boot 4 `JsonMapper` auto-configuration; `blank-service make install` with local parent `1.0.0-alpha.lg93.20260715.7` |
| REQ-002 — no throughput degradation | NOT VERIFIED | Kafka publication and batch consumption pass, but no before/after throughput measurement exists |
| REQ-003 — persisted data compatibility | PASS | `blank-service` JPA/Liquibase integration tests and ATDD pass against PostgreSQL 17 |

## Stack Evidence

| Component | Resolved version |
|-----------|------------------|
| Spring Boot | 4.0.0 |
| Spring Framework | 7.0.1 |
| Spring Kafka | 4.0.0 |
| Kafka clients | 4.1.1 |
| Jackson | 3.0.2 for Boot-owned serialization; Jackson 2.20.1 remains transitively isolated for Avro/Confluent/logstash |
| Testcontainers | 2.0.2 |

## Commands

- `./gradlew clean build --warning-mode all` — PASS
- `./gradlew :lg5-spring-kafka:lg5-spring-kafka-producer:dependencyInsight --dependency kafka-clients --configuration runtimeClasspath` — PASS, resolves 4.1.1
- `make publish-local VERSION=1.0.0-alpha.lg93.20260715.7` — PASS; version verified absent before publication
- `make install` in `/Users/luis.quiroga/Documents/lg/labs/blank-service` — PASS, including unit, integration and Cucumber ATDD suites

## Residual Warnings

- Logback configuration emits deprecated/unknown-property warnings during local integration tests.
- Cucumber warns that the classpath resource selector should be replaced by a package selector.
- Mockito dynamic-agent and Java native-access warnings remain non-blocking.

## Next Gate

Capture a reproducible Kafka serialization/consumption throughput baseline and compare it against the pre-migration version. The feature can be marked VERIFIED when REQ-002 passes its target without regression.
