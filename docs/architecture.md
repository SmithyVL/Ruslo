---
name: architecture
description: Architecture patterns, package structure, DTO/Entity, thin controller. Загружается при работе с архитектурой.
---

# Architecture Patterns — Ruslo

## Architecture

- Thin controller → Handler (`@Service` in `controller` package) → Service → Repository
- Controller in microservice implements `*Client` interface from `libs/dto`
- `starter/client` contains `*ClientImpl` implementations on RestClient
- No JPA relationships — foreign keys as `long` IDs
- `@CreationTimestamp` for all timestamp fields
- Position-based ordering for channels and messages
- MemberRole as associative entity

## Package Structure

```
tech.ruslo
├── <service>          # Application, controller, service, mapper, exception
│   ├── controller/    # Controller (Client interface) + Handler (@Service)
│   ├── database/      # entity, repository
│   ├── service/       # Service, ServiceImpl
│   └── exception/     # ControllerAdvice, *Errors enum
├── core               # exceptions, database (BaseEntity)
├── channel.dto        # ChannelDto, MessageDto, ChannelTypes
├── server.dto         # ServerDto, MemberDto, Permissions
└── user.dto           # UserDto
```

## DTO/Entity

- DTO = Java records
- Entity = BaseEntity + Lombok
- Mapper = public final utility class
- DTO → Entity via mapper (not directly)

## Hard Constraints

- ❌ `catch (Throwable)` — only `Exception` or narrower
- ❌ `Optional` in parameters/fields/constructors
- ❌ Manual constructors/getters — use Lombok
- ❌ Comments in code — extract logic into method with clear name
- ❌ Jackson 2 (`com.fasterxml.jackson.databind`) — only Jackson 3
- ❌ Magic numbers/strings — every number/literal must be a constant
