---
kind: data-model
name: data-model
version: 0.1.0
---

# Data model — LG-93-jackson-3-migration

## Bounded context

The serialization context handles internal data transformation across all infrastructure modules. It does not own domain logic, just the mapping mechanics.

## Aggregates & entities

- N/A — _(reason: No new aggregates introduced.)_

## Domain events

- N/A — _(reason: No new domain events introduced.)_

## Outbox payloads

- N/A — _(reason: Outbox shape remains unchanged.)_

## REST DTOs

- N/A — _(reason: API contracts unchanged.)_

## Avro schemas

- N/A — _(reason: Avro schemas unchanged.)_

## JPA tables

- N/A — _(reason: JPA table structure unchanged.)_

## Idempotency strategy

The migration ensures that existing deserialization behaviors for properties, types, and custom serializers are maintained by the new Jackson 3 `ObjectMapper` instance, adhering to RULE-009/RULE-010.

## Definition of Done (Data model)

- [x] Every aggregate has at least one invariant declared.
- [x] `version` field present on every aggregate that is updated (RULE-008).
- [x] Domain events are pure POJOs (no Spring, no Avro).
- [x] Outbox payload distinct from domain event when they cross a service boundary.
- [x] Every Kafka topic has an Avro schema with explicit compatibility mode.
- [x] Idempotency strategy stated for every consumer-side handler.
