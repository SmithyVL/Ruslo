# Архитектура

## Слои

Каждый запрос проходит через четыре слоя:

```
Controller → Handler → Service → Repository
```

- **Controller** — тонкий: только маршрутизация и делегирование. Реализует интерфейс `*Client` из `libs/dto`.
- **Handler** — `@Service` в пакете `controller`. Преобразует DTO ↔ Entity, вызывает Service.
- **Service** — вся бизнес-логика. Работает с Entity, не знает о DTO.
- **Repository** — доступ к данным. Знает только о Entity.

## Пакеты

```
tech.ruslo
├── <service>
│   ├── controller/    # Controller + Handler
│   ├── database/      # entity, repository
│   ├── service/       # Service, ServiceImpl
│   └── exception/     # ControllerAdvice, *Errors
├── core               # BaseEntity, исключения
├── channel.dto        # ChannelDto, MessageDto, ChannelTypes
├── server.dto         # ServerDto, MemberDto, Permissions
└── user.dto           # UserDto
```

## DTO и Entity

- DTO — Java records, живут в `libs/dto`.
- Entity — наследуют `BaseEntity` (id), anotации Lombok (`@Getter`, `@Setter`, `@SuperBuilder`).
- Преобразование DTO ↔ Entity — через Mapper (final utility-класс), не напрямую.

## Ключи и связи

- Внешние ключи — primitve `long` поля, без JPA-связей (`@ManyToOne` и т.п.).
- Связи_many_to_many_ реализованы через ассоциативные сущности (например, `MemberRole`).