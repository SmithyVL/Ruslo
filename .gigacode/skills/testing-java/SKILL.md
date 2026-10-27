---
apply: always
name: testing-java
description: Единый источник тестовых конвенций Java — Handler-тесты (@SpringJUnitConfig + static mock + @Bean), мокаются только внешние границы, service живьём, naming, @Nested, Assertions. Загружается при работе с тестами.
---

# Testing Java — Project Conventions

## Handler-тесты (основной слой)

**Паттерн Handler-теста:**

```java
@SpringJUnitConfig(Config.class)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
@RequiredArgsConstructor
class EntityHandlerTest {
    private static final EntityRepository REPO = mock(EntityRepository.class);
    private static final ExternalClient CLIENT = mock(ExternalClient.class);

    @Autowired
    private EntityHandler handler;

    @Configuration
    static class Config {
        @Bean static EntityRepository repo() { return REPO; }
        @Bean static ExternalClient client() { return CLIENT; }
        @Bean static EntityService service(EntityRepository r) {
            return new EntityServiceImpl(r);
        }
        @Bean static EntityHandler handler(EntityService s, ExternalClient c) {
            return new EntityHandler(s, c);
        }
    }
}
```

**Правила:**

- `@MockitoBean` НЕ используется — только `mock()` + `@Bean` в `@Configuration`
- `private static final` моки ДО поля `@Autowired handler`
- `@TestConstructor(autowireMode = ALL)` — обязателен
- Сервисы создаются реально: `new EntityServiceImpl(REPO)` — тестируется реальная бизнес-логика
- Бины инжектятся Spring: `@Autowired` handler, не ручное создание
- Мокаются ТОЛЬКО внешние границы (Repository, *Client, Kafka, WebSocket)

## Иерархия тестов

1. **Handler-тесты** — `@SpringJUnitConfig` + `@TestConstructor(ALL)` + static mock
2. **Service-тесты** — реальный сервис + мокаются репозитории
3. **Smoke-тесты** — `@SpringJUnitConfig` без БД, `contextLoads()`
4. **Client-тесты** — WireMock для `*Client` интерфейсов
5. **Mapper-тесты** — `toDto()` / `toEntity()` через `@Nested class ConvertToEntity/ConvertToDto`
6. **ControllerAdvice-тесты** — HTTP статусы 404, 409 через `@Nested class HandleNotFound/HandleConflict`

## Именование

- **Методы тестов**: `given_valid_entity_when_action_then_returns_result` или
  `valid_entity_when_saved_then_returns_dto_with_id`
- **@Nested классы**: `CamelCase` (например, `class SaveEntity`, `class FindEntity`)
- **Имена тестовых классов**: `LowerCase` (например, `class entityHandlerTest`)

## Ассерты и статические импорты

- **AssertJ**: `assertThat`, `assertThatThrownBy`
- **Mockito**: `when`, `verify`, `any`, `doThrow`, `mock`
- **Collections**: `of`, `empty`, `builder`
- **HTTP**: `AUTHORIZATION` (HttpHeaders), `UNAUTHORIZED` (HttpStatus), `APPLICATION_JSON`
- **Security**: `HTTP` (SecurityScheme.Type)
- **Mapper**: `toDto`, `toEntity`, `valueOf`
- **Errors**: `ENTITY_NOT_FOUND`, `ENTITY_ALREADY_EXISTS` и т.д.
- **Constants**: `DEFAULT_LIMIT`, `DEFAULT_PAGE_SIZE`, `DEFAULT_TIMEZONE`
- **Math**: `max`
- **Objects**: `requireNonNull`

## Client-тесты (WireMock)

```java
@SpringBootTest(classes = {...})
@EnableWireMock
@TestConstructor(autowireMode = ALL)
@RequiredArgsConstructor
class ExternalClientImplTest {
    @Value("${wiremock.server.port}")
    private int port;

    @Nested
    class Save {
        @Test
        void valid_entity_when_saved_then_returns_dto() {
            // stub + verify
        }
    }
}
```
