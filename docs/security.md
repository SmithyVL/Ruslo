---
name: security
description: JWT, BCrypt, authorization, input validation. Загружается при работе с безопасностью.
---

# Security Patterns — Ruslo

## JWT

- Key mandatory without default
- Issuer: `${JWT_ISSUER:Ruslo}`
- Expiration: `${JWT_EXPIRATION:PT1H}` (overridden via docker-compose = P30D)
- jjwt 0.13+ (`Jwts.parser().verifyWith()`)
- Validate issuer, expiration, signature

## Password Encoding

- BCrypt/PBKDF2 only
- No MD5/SHA
- Password not logged or returned in DTO

## Authorization

- Authorization checked against resource (not only authentication)
- Ownership checks: `server_id`, `author_id`
- Public vs private endpoints

## Input Validation

- Input validated at boundary (controller)
- DTOs validated
- No raw SQL in `@Query` without parameters
- No string concatenation in SQL

## Error Handling

- Error messages not leaked (stack traces, internal details)
- No secret leak in error responses
