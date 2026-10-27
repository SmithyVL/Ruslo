# Ruslo — Context Summary

> Последнее обновление: **2026-10-27**
> Git branch: **master**

## Стек

- **Java 25**, **Spring Boot 4.1.0**, **Jackson 3** (`tools.jackson`), **Lombok**
- **Gradle 9.7.0** с Kotlin DSL, version catalog
- **PostgreSQL** (по БД на микросервис), **Hibernate 6** (`@CreationTimestamp`)
- **jjwt 0.13+** (`Jwts.parser().verifyWith()`), **JWT TTL = PT1H** по умолчанию, переопределяется через
  `JWT_EXPIRATION` (в docker-compose = P30D)
- **Testcontainers** (управляется Spring Boot BOM), **WireMock 4.1.0**

## Архитектура

- **4 микросервиса**: gateway (8082), channel (8081), server (8083), user (8084)
- **libs/**: shared библиотеки (DTO, exceptions-core, database-core, yml-expander, date-format)
- **starter/**: client starters (`*ClientImpl` реализации на RestClient), technology starters (security, websocket)
- **libs/dto**: содержит DTO records + `*Client` интерфейсы (серверная сторона HTTP-контракта)

### Зависимости микросервисов

- **gateway** → user-service, server-service, channel-service, security, websocket
- **channel** → user-dto, database-core, exceptions-core
- **server** → user-dto, database-core, exceptions-core
- **user** → standalone

## Ключевые решения

### Архитектурные

- **Тонкий контроллер** → Handler (`@Service` в `controller` пакете) → Service → Repository
- **Контроллер** в микросервисе реализует `*Client` интерфейс из `libs/dto`
- **starter/client** содержит `*ClientImpl` реализации на RestClient
- **Нет JPA relationships** — foreign keys как `long` IDs
- **@CreationTimestamp** для всех timestamp полей
- **Position-based ordering** для Channel и Message
- **MemberRole** как ассоциативная сущность

### Технические

- **JWT ключ обязателен** без дефолта. Issuer: `${JWT_ISSUER:Ruslo}`, Expiration: `${JWT_EXPIRATION:PT1H}`
- **Sealed interfaces** для ReadEvent (`permits IdentifyDto`)
- **Jackson 3** (`tools.jackson.databind.json.JsonMapper`) + Jackson 2 annotations
- **Docker**: multi-stage builds, JRE-only runtime, YAML anchors в docker-compose

### Конфигурация

- **application.yml**: `SERVICE_PORT` (8081=channel, 8082=gateway, 8083=server, 8084=user)
- **security.yml**: externalized через `YmlPropertySourceFactory`
- **permitAllPaths**: `/swagger-ui/**`, `/v3/api-docs/**`, `/auth/**`, `/ws/**`

## Структура пакетов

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

## Паттерны кода

### Handler (@Service)

```java
@RequiredArgsConstructor
@Service
public class UserHandler {
    private final UserService userService;

    public UserDto save(UserDto userDto) {
        return toDto(userService.saveUser(toEntity(userDto)));
    }
}
```

### Controller (implements Client)

```java
@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController implements UserClient {
    private final UserHandler userHandler;

    @PostMapping
    @Override
    public UserDto save(@RequestBody UserDto userDto) {
        return userHandler.save(userDto);
    }
}
```

## Тесты

- **Handler tests**: @SpringJUnitConfig + @TestConstructor (autowireMode=ALL) + @RequiredArgsConstructor
- **@MockitoBean** + **private final**: внешние границы (Repository, *Client, WebSocket)
- **Handler внедряется через конструктор** (не @Autowired)
- **Порядок полей**: Handler сначала, потом @MockitoBean
- **Мокаются ТОЛЬКО внешние границы**: repositories, external clients, WebSocket storage
- **❌ ServiceImpl тесты удалены**: 6 файлов удалено
- **Naming**: given_when_then формат
- **@Nested**: camelCase

## Docker

- **Multi-stage builds**: builder (JDK) → runtime (JRE)
- **.dockerignore**: корневой, исключает `.gradle/`, `build/`, `.idea/`
- **Без пустых строк в конце файлов**

## Жёсткие запреты

- ❌ `catch (Throwable)` — только `Exception` или уже
- ❌ `Optional` в параметрах/полях/конструкторах
- ❌ Ручные конструкторы/геттеры — использовать Lombok
- ❌ Комментарии в коде — вынести логику в метод с понятным именем
- ❌ Jackson 2 (`com.fasterxml.jackson.databind`) — только Jackson 3
- ❌ Магические числа/строки — каждое число/литерал должен быть константой

## Quirks

1. **Handler = @Service** в `controller` пакете
2. **Controller = *Client** интерфейс
3. **Нет JPA relationships** — foreign keys как `long` IDs
4. **Jackson 3 + Jackson 2 annotations** — работает из-за совместимости
5. **YmlPropertySourceFactory** — загружает `.yml` вместо `.properties`

## Зависимости (версии)

- `springBoot = "4.1.0"`
- `lombokPlugin = "9.7.0"`
- `jwt = "0.13.0"` (jjwt 0.13+)
- `springDoc = "3.1.0"`
- `wiremockSpringBoot = "4.1.0"`
- Testcontainers — managed by Spring Boot BOM

## 2026-10-27: Аудит агентной инфраструктуры (2-й раунд)

1. ✅ Исправлена сломанная ссылка `session-management.md` → AGENTS.md (удалена)
2. ✅ Перенесён session lifecycle в `core-agent.md` с явным триггером завершения сессии
3. ✅ Сокращён tech-lead Lens (убраны дубли конвенций AGENTS.md)
4. ✅ Убран Component Spec из product-designer (frontend-специфика)
5. ✅ Сокращён domain knowledge в product-designer и product-manager (ссылка на system-analyst)
6. ✅ Сокращён qa-engineer Handler Test Pattern (ссылка на testing/SKILL.md)
7. ✅ Исправлен относительный путь `testing/SKILL.md` → `.gigacode/skills/testing-java/SKILL.md` в tdd-java
8. ✅ Исправлена опечатка `ответствености` → `ответственности` в devops-engineer
9. ✅ Все ссылки проверены — все файлы существуют

## 2026-10-27: Раунд 4 — Вынос проектной специфики в docs/

1. ✅ Созданы 6 файлов в `.gigacode/project/`: backend, testing, architecture, deployment, domain, security
2. ✅ Очистлены все 11 агентских файлов от проектной специфики
3. ✅ Все агенты теперь содержат только ссылки на `.gigacode/project/`
4. ✅ Убран code-reviewer из Routing Table (Pre-Result Check — автоматический вызов)
5. ✅ Убран Session Handoff Protocol из session-management.md (дублирует core-agent.md)
6. ✅ Убрано "Начало сессии" из core-agent.md (дублирует session-management.md)
7. ✅ code-reviewer проверяет `.gigacode/skills/java-clean-code/SKILL.md` вместо AGENTS.md
8. ✅ Исправлена опечатка `aliasunless` → `alias unless` в frontend-engineer.md
9. ✅ Переименовано "Порядок работы агента" → "Порядок работы" в skills
10. ✅ general-purpose: "перенаправить к tdd-java" → "tdd-java auto-skill, используем внутри"
11. ✅ product-designer: убрано "Component hierarchy planning" из Use For
12. ✅ AGENTS.md обновлён — добавлена ссылка на `.gigacode/project/`
13. ✅ Экономия контекста: ~180 строк (210 → 30 строк проектной специфики в агентах)

## 2026-10-27: Раунд 5 — Перенос project/ в docs/ + инициализация нового проекта

1. ✅ Перемещён `.gigacode/project/` → `docs/` (корень проекта)
2. ✅ Обновлены все ссылки в 11 агентских файлах: `.gigacode/project/` → `docs/`
3. ✅ Обновлены все ссылки в AGENTS.md, session-management.md, core-agent.md
4. ✅ Добавлена инициализация docs/ для нового проекта (session-management.md)
5. ✅ core-agent.md: проверка наличия `docs/` при загрузке проектной специфики

## 2026-10-27: Раунд 6 — Автоматическая настройка нового проекта

1. ✅ Добавлена автоматическая настройка в session-management.md — ai-engineer предлагает два варианта
2. ✅ ai-engineer.md: триггер автоматической настройки (CONTEXT.md отсутствует или пустой)
3. ✅ agent-architect.md: workflow автоматической настройки с дефолтными значениями
4. ✅ AGENTS.md: ссылка на автоматическую настройку
5. ✅ Дефолтные значения: Java 25, Spring Boot 4.1, Gradle 9.7, PostgreSQL, Docker, WebSocket, JWT
6. ✅ Диалог: "Предложу автоматическую настройку — займёт 1 минуту. Хотите?"

## Agent Infrastructure (`.gigacode/`)

### Permissions

- **Allow-list approach**: только явные команды разрешены
- **Git read-only**: status, diff, log, show, remote -v
- **Git write-operations**: ЗАПРЕЩЕНЫ
- **Build**: gradlew (все варианты)

### Rules

- **git-prohibited-commands.md**: полный запрет на git write-operations
- **task-parallelism.md**: дробление задач > 3 шагов на параллельные подзадачи
- **settings.json**: allow-list permissions для shell-команд

### Agents (11)

- **agent-architect**, **tech-lead**, **backend-engineer**, **devops-engineer**
- **frontend-engineer**, **product-designer**, **product-manager**, **qa-engineer**
- **system-analyst**, **general-purpose**, **code-reviewer**

### Skills

- **java-clean-code**, **tdd-java** (core rules всегда)
