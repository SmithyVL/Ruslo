# Домен

## Сущности

- **User** — username, passwordHash, createdDate.
- **Server** — ownerId, name, defaultRoleId, createdDate.
- **Channel** — type (TEXT/VOICE), serverId, name, position, parentId.
- **Message** — channelId, authorId, type, content, position, createdDate, updatedDate.
- **Member** — serverId, userId, joiningDate.
- **Role** — serverId, name, permissions, position.
- **MemberRole** — ассоциативная сущность (member + role).

## Workflow

1. **Регистрация** — валидация username → кодирование пароля → генерация JWT.
2. **Создание сервера** — сохранение → дефолтная роль → owner member → связывание роли.
3. **Создание канала** — проверка сервера → расчёт позиции → сохранение.
4. **Сообщение** — проверка канала → расчёт позиции → сохранение → broadcast через WebSocket.
5. **Участники** — вступление → назначение роли → разрешения.

## Бизнес-правила

- Позиционная сортировка для Channel и Message (не по дате).
- Внешние ключи — primitve `long`, без JPA-связей.
- `@CreationTimestamp` для создаваемых полей; `updatedDate` — без аннотации.
- JWT ключ обязателен, без дефолта.
- Проверка уникальности username через HTTP 404.
- MemberRole — ассоциативная сущность, не `@ManyToMany`.

## Поток данных

```
DTO → Entity builders → Repository save
WebSocket events → sealed interface ReadEvent
RestClient → межсервисные вызовы (*ClientImpl)
```