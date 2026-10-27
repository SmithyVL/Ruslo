---
name: testing
description: Handler-test pattern, test hierarchy, naming, assertions. Загружается при работе с тестами.
---

# Testing Patterns — Ruslo

## Handler Test Pattern (primary layer)

```java
@SpringJUnitConfig(Config.class)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
@RequiredArgsConstructor
class ChannelHandlerTest {
    private static final ChannelRepository REPO = mock(ChannelRepository.class);
    private static final ChannelClient CLIENT = mock(ChannelClient.class);

    @Autowired
    private ChannelHandler handler;

    @Configuration
    static class Config {
        @Bean static ChannelRepository repo() { return REPO; }
        @Bean static ChannelClient client() { return CLIENT; }
        @Bean static ChannelService service(ChannelRepository r) {
            return new ChannelServiceImpl(r);
        }
        @Bean static ChannelHandler handler(ChannelService s, ChannelClient c) {
            return new ChannelHandler(s, c);
        }
    }
}
```

### Rules

- `@MockitoBean` NOT used — only `mock()` + `@Bean` in `@Configuration`
- `private static final` mocks BEFORE `@Autowired handler` field
- `@TestConstructor(autowireMode = ALL)` — mandatory
- Services created real: `new ChannelServiceImpl(REPO)` — real business logic
- Bins injected via Spring: `@Autowired` handler, not manual creation
- Mock ONLY external boundaries (Repository, `*Client`, Kafka, WebSocket)

## Test Hierarchy

1. **Handler tests** — `@SpringJUnitConfig` + `@TestConstructor(ALL)` + static mock
2. **Service tests** — real service + mocked repositories
3. **Smoke tests** — `@SpringJUnitConfig` without DB, `contextLoads()`
4. **Client tests** — WireMock for `*Client` interfaces
5. **Mapper tests** — `toDto()` / `toEntity()` via `@Nested class ConvertToEntity/ConvertToDto`
6. **ControllerAdvice tests** — HTTP status 404, 409 via `@Nested class HandleNotFound/HandleConflict`

## Naming

- **Test methods**: `given_valid_user_when_authenticate_then_returns_token` or
  `valid_user_when_saves_then_returns_dto_with_id`
- **@Nested classes**: `CamelCase` (e.g., `class SaveUser`, `class FindUser`)
- **Test class names**: `LowerCase` (e.g., `class channelHandlerTest`)

## Assertions & Static imports

- **AssertJ**: `assertThat`, `assertThatThrownBy`
- **Mockito**: `when`, `verify`, `any`, `doThrow`, `mock`
- **Collections**: `of`, `empty`, `builder`

## Test Strategy

### Level 1 — Unit (Handler)

- Test business logic via Handler
- Mock ONLY external boundaries: Repository, `*Client`, WebSocket
- Service impl — real object, not mock

### Level 2 — Integration

- Testcontainers for PostgreSQL
- H2 for unit tests of repositories
- Transaction rollback after each test

### Level 3 — Contract (API)

- WireMock for HTTP contracts
- 4xx, 5xx error handling
- Idempotency checks

### Level 4 — WebSocket

- Connection states (connected, disconnected, reconnecting)
- Message streaming
- Session management
