---
name: backend
description: Backend patterns, API design, transactions, migrations, reliability. Загружается при работе с backend-задачами.
---

# Backend Patterns — Ruslo

## API Design

### Contract

- Input validated at boundary (controller → Handler)?
- Authorization checks resource ownership (not only authentication)?
- Duplicate/retry/timeout/partial write handled?
- Errors without secret leakage?
- DTO records match `*Client` interface contract?

### Patterns

- Controller thin: only routing + delegation to Handler
- Handler = `@Service` in `controller` package
- Service contains all business logic
- Repository knows nothing about DTOs (only entities)
- Error enum with `format(Object... args)` method

## Transactions

- `@Transactional` on Service methods
- Conflict handling: `DuplicateException` → 409
- Not found: `NotFoundException` → 404
- Ownership checks: `server_id`, `author_id`

## Migrations

- No Liquibase: `spring.jpa.hibernate.dd-auto: update`
- Column names: snake_case
- Table names: snake_case plural
- Unique constraints on new fields
- Backward compatible with old code

## Reliability

- Idempotency for write operations
- Retries and timeouts for external calls (`*Client`)
- Partial failure handling
- Observability via logs and metrics
