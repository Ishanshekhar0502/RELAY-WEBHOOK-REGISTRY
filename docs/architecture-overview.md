# Architecture Overview

## Initial logical components

```text
Producer
   |
   v
Relay API -----> PostgreSQL (durable event + delivery state)
   |                         ^
   v                         |
Kafka topic                  | attempt/status updates
   |
   v
Delivery worker ----HTTP----> Customer endpoint
   |
   +----> attempt result / retry scheduling
```

## Initial responsibility boundaries

- **API layer:** HTTP contract, authentication boundary, request validation.
- **Application layer:** use cases such as RegisterEndpoint and AcceptEvent.
- **Domain layer:** endpoint, event, delivery, attempt, and lifecycle rules.
- **Infrastructure layer:** PostgreSQL repositories, Kafka producer/consumer, HTTP delivery client.

## Important design constraint

The database is the source of truth for accepted events and delivery state. Kafka is used to distribute work, not as the only durable record of business state.

## Questions to resolve during design

1. How do we atomically persist an event and publish work? Evaluate transactional outbox.
2. What is the delivery identity? Likely event + endpoint.
3. How are retries scheduled without holding a worker thread asleep?
4. How do workers claim deliveries safely?
5. What happens if the receiver succeeds but Relay crashes before recording success?
6. How do we prevent stale workers from overwriting newer state?
