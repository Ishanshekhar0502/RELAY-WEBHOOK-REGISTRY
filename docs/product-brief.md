# Relay — Product Brief

## Problem

Applications that integrate with external HTTP endpoints need more than a one-off HTTP request when delivery matters. They need durable event acceptance, asynchronous delivery, retry policies, attempt history, and a way to inspect or replay failures.

## Product promise

Relay provides one place to register webhook destinations, submit events, and observe delivery outcomes.

## Primary actors

- **Producer application:** sends an event to Relay.
- **Developer/operator:** registers endpoints and inspects delivery history.
- **Delivery worker:** attempts HTTP delivery and records the result.

## MVP scope

### In scope
- Endpoint registration and management
- Event ingestion API
- Durable event and delivery records
- Asynchronous delivery
- Attempt history and response metadata
- Bounded retry with backoff
- Manual replay
- Basic dashboard

### Explicitly out of scope for the first MVP
- Multi-region deployment
- Complex tenant billing
- Custom scripting/transforms
- Full analytics warehouse
- Exactly-once delivery guarantees
- Production-grade secrets management

## Delivery semantics

Relay will target **at-least-once delivery**. A destination may receive the same event more than once, so consumers should use the stable event ID for deduplication. Exactly-once HTTP delivery cannot be guaranteed across network and process failures.

## First end-to-end demo

1. Register a local test receiver endpoint.
2. Submit an event to Relay.
3. Observe Relay persist and enqueue the delivery.
4. Observe the worker call the receiver.
5. Inspect the successful attempt in Relay.
6. Make the receiver return an error and observe retry attempts.
7. Replay a terminally failed delivery manually.
