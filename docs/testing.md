# Тестирование

## Паттерн Handler-теста

Основной слой — тесты через Handler. Границы модуля мокаются через `@MockitoBean`, внутренние классы — реальные бины.

```java
@SpringJUnitConfig(Config.class)
@TestConstructor(autowireMode = TestConstructor.AutowireMode.ALL)
class ChannelHandlerTest {
    @MockitoBean
    private ChannelRepository repository;

    @MockitoBean
    private ChannelClient client;

    @Autowired
    private ChannelHandler handler;

    @Configuration
    static class Config {
        @Bean
        static ChannelService service(ChannelRepository repository) {
            return new ChannelServiceImpl(repository);
        }

        @Bean
        static ChannelHandler handler(ChannelService service, ChannelClient client) {
            return new ChannelHandler(service, client);
        }
    }
}
```

### Правила

- Мокаются только внешние границы: Repository, `*Client`, WebSocket, время/случайность.
- Внутренние классы (Service, Handler) — реальные бины, не моки.
- `@TestConstructor(autowireMode = ALL)` — обязательно.
- Сервисы создаются настоящими: `new ChannelServiceImpl(repository)`.
- Бины внедряются через Spring: `@Autowired` handler.

## Иерархия тестов

1. **Handler-тесты** — `@SpringJUnitConfig` + `@MockitoBean` для границ.
2. **Service-тесты** — настоящий сервис + `@MockitoBean` репозиториев.
3. **Интеграционные** — `@DataJpaTest` + H2 в режиме PostgreSQL. Docker не нужен.
4. **Smoke-тесты** — `@SpringJUnitConfig` без БД, `contextLoads()`.
5. **Client-тесты** — WireMock для интерфейсов `*Client`.
6. **Mapper-тесты** — `toDto()` / `toEntity()` через `@Nested`.
7. **ControllerAdvice-тесты** — HTTP-статусы 404, 409 через `@Nested`.

## Именование

- Тест-методы: `given_valid_user_when_authenticate_then_returns_token`.
- `@Nested`-классы: `CamelCase` (`SaveUser`, `FindUser`).
- Тест-классы: `XxxTest` по тестируемому классу (`ChannelHandlerTest`).

## Ассерты

- AssertJ: `assertThat`, `assertThatThrownBy`.
- Mockito: `when`, `verify`, `any`, `doThrow`, `mock`.

## Стратегия

### Unit (Handler)

- Бизнес-логика через Handler.
- Моки: только Repository, `*Client`, WebSocket.
- Service — настоящий объект.

### Интеграционные (репозитории)

- `@DataJpaTest` + H2 (`MODE=PostgreSQL`).
- Проверяются реальные запросы: JPQL, ограничения, транзакции.
- Откат транзакции после каждого теста.

### Контрактные (API)

- WireMock для HTTP-контрактов.
- Обработка ошибок 4xx, 5xx.

### WebSocket

- Состояния соединения, стриминг сообщений, управление сессиями.