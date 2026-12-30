# ADR 0001: At-least-once webhook delivery

- Status: Proposed
- Date: 2026-12-30

## Context

HTTP delivery crosses a network boundary. A receiver may process a request while the response is lost, or Relay may crash before persisting the successful outcome. Relay cannot distinguish every such case.

## Decision

Relay targets at-least-once delivery and exposes a stable event identifier so receivers can implement idempotency. Relay records each delivery attempt and makes duplicate delivery semantics explicit in its documentation.

## Consequences

- A webhook may be delivered more than once.
- Consumers should deduplicate using the event identifier.
- Relay can retry transient failures without claiming exactly-once semantics.
- We must carefully model attempt state and recovery.
