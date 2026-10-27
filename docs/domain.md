---
name: domain
description: Domain entities, business rules, workflows, data flow. Загружается при работе с доменом.
---

# Domain Model — Ruslo

## Core Entities

- **User**: username, passwordHash, createdDate
- **Server**: ownerId, name, defaultRoleId, createdDate
- **Channel**: type (TEXT/VOICE), serverId, name, position, parentId
- **Message**: channelId, authorId, type, content, position, createdDate, updatedDate
- **Member**: serverId, userId, joiningDate
- **Role**: serverId, name, permissions, position
- **MemberRole**: associative entity (user + role + permissions)

## Key Workflows

1. **User Registration**: username validation → password encoding → JWT generation
2. **Server Creation**: save server → create default role → create owner member → link role
3. **Channel Creation**: validate server exists → check position → save channel
4. **Message Flow**: validate channel → calculate position → save → broadcast via WebSocket
5. **Member Management**: join server → assign role → grant permissions

## Business Rules

- Position-based ordering for Channel and Message (not createdDate)
- No JPA relationships — foreign keys as `long` IDs
- `@CreationTimestamp` for all timestamp fields
- JWT key mandatory without default
- Username uniqueness check via HTTP 404 signal
- MemberRole as associative entity (not `@ManyToMany`)

## Data Flow

- Controller → Handler → Service → Repository
- DTO records → Entity builders → Repository save
- WebSocket events via sealed interface ReadEvent
- RestClient for inter-service calls (`*ClientImpl`)
