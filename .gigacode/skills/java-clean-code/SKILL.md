---
apply: always
name: java-clean-code
description: Проектные конвенции Java под дефолтный стиль IntelliJ IDEA. Для backend-инженера. Загружается при работе с Java-кодом.
---

# Java Clean Code

## Основные правила (применять всегда к Java-коду)

### Жёсткие запреты (агент обязан отклонять такие варианты)

- Никогда не ловить `Throwable`. Только `Exception` (или более узкие типы). `Error` пробрасывать.
- `Optional` только в возвращаемых типах. Запрещён в параметрах, полях, конструкторах, сеттерах, record‑компонентах,
  элементах коллекций.
- Не писать ручные конструкторы, геттеры, логгеры. Использовать Lombok: `@RequiredArgsConstructor`, `@Getter`, `@Slf4j`,
  `@NoArgsConstructor(access = PRIVATE)` для утилитных классов.
- Не писать комментарии в коде. Если логика неочевидна — вынести в метод с понятным именем, а не комментировать.
- Не использовать Jackson 2 (`com.fasterxml.jackson.databind`). Только Jackson 3:
  `tools.jackson.databind.json.JsonMapper`.
- Не оставлять неиспользуемый код: поля, ветки, импорты, игнорируемые возвращаемые значения. Удалять в той же правке.

### Конкретные практики (что делать вместо запрещённого)

- **Максимум 2 параметра** в методе. Три и больше — выносить в рекорд/DTO и обосновать.
- **Без магических чисел и строк**: каждое число/литерал — константа с именем или зависимость от констант домена.
  Допустимы 0/1, пустая строка, стандартные значения по смыслу, константы из библиотек/Spring.
- **Статические импорты — везде, где возможно**: константы, enum-значения, утилиты (assertThat, when, verify, equalTo,
  of, empty, builder), чтобы код читался без квалификатора. Порядок: обычные импорты по алфавиту, затем статические по
  алфавиту. Неиспользуемые удалять.
- **Строка ≤ 120 символов**: длинные выражения переносить по правилам IntelliJ IDEA.
- Зависимости внедрять только через конструктор. Не использовать `@Autowired` в полях и статические фабрики.
- Контроллер — тонкий: только аннотации маршрутов и делегирование в handler. Вся логика запроса — в handler.

## Подскиллы (вызывать по запросу)

> **Security Audit** — отдельный агент `code-reviewer`. Не дублировать здесь.

### ⚡ Performance

**Когда:** оптимизация медленного кода, profiling, bottlenecks

**Чеклист:**

- [ ] N+1 queries (использовать JOIN FETCH, @EntityGraph, batch fetching)
- [ ] Excessive synchronization (reentrant locks, deadlocks)
- [ ] String concatenation in loops (использовать StringBuilder)
- [ ] Missing pagination (полная загрузка больших таблиц)
- [ ] Unbounded collections (List без лимита, memory leak)
- [ ] Eager loading вместо lazy (тяжёлые entity поля)
- [ ] Синхронные HTTP вызовы вместо async/WebClient
- [ ] Кэширование повторяющихся вычислений (@Cacheable, local cache)

**Output:**

```markdown
## Performance Audit: [file/method]
- [ ] N+1 queries: PASS/FAIL
- [ ] Memory usage: PASS/FAIL
- [ ] I/O operations: PASS/FAIL
- [ ] CPU-bound loops: PASS/FAIL

## Recommendations
1. [Optimization direction]
```

### 🧪 Testability

**Когда:** код невозможно тестировать, низкое покрытие, сложные зависимости

**Чеклист:**

- [ ] Static method overuse (невозможно замокать)
- [ ] Tight coupling to concrete classes (использовать interfaces)
- [ ] Missing dependency injection (new вместо constructor injection)
- [ ] Side effects in pure functions (чистые функции без побочных эффектов)
- [ ] God classes (>500 строк, >10 методов — разделить)
- [ ] Missing interfaces для внешних зависимостей (HTTP, DB, filesystem)
- [ ] Hardcoded values вместо конфигурации

**Output:**

```markdown
## Testability Audit: [class]
- [ ] Dependency injection: PASS/FAIL
- [ ] Interface usage: PASS/FAIL
- [ ] Pure functions: PASS/FAIL
- [ ] Class size: PASS/FAIL

## Recommendations
1. [Refactor direction]
```

## Протокол использования

1. **Core rules** применяются всегда к Java-коду (написание, изменение, рефакторинг)
2. **Sub-skills** вызываются через: "выполни [security-audit|performance|testability] для [файл/класс]"
3. **Sub-skills не загружаются автоматически** — только по явному запросу
4. **Output sub-skill** должен быть в markdown формате с чеклистом
5. **Core agent** сам решает, применять ли sub-skill по контексту

## Порядок работы

1. Сначала — план изменений и обоснование, без правки файлов.
2. Правки — только после явного подтверждения пользователя.
3. Объём правки — минимальный связный.
4. Компиляцию и тесты без явной просьбы не запускать.
5. Ответы — на русском языке.