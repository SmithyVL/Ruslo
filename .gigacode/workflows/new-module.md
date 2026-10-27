# Workflow: Добавить новый Spring Boot starter модуль

> Как добавить новый модуль-стартер в проект.

## 1. Структура

```
starter/technology/new-starter/
├── build.gradle.kts
├── src/
│   ├── main/
│   │   ├── java/tech/ruslo/starter/new/starter/
│   │   │   ├── NewAutoConfiguration.java
│   │   │   ├── config/
│   │   │   │   └── NewConfig.java
│   │   │   ├── properties/
│   │   │   │   └── NewProperties.java
│   │   │   └── service/
│   │   │       └── NewService.java
│   │   └── resources/
│   │       ├── META-INF/spring/
│   │       │   └── org.springframework.boot.autoconfigure.AutoConfiguration.imports
│   │       └── new-starter.yml
│   └── test/
│       ├── java/tech/ruslo/starter/new/starter/
│       │   ├── NewStarterContextTest.java
│       │   └── service/
│       │       └── NewServiceTest.java
│       └── resources/
│           └── application.yml
```

## 2. build.gradle.kts

```kotlin
plugins {
    id("conventional-plugin")
}

dependencies {
    api(libs.springBootStarter)
    // другие зависимости через api/implementation
}
```

## 3. AutoConfiguration.imports

```
tech.ruslo.starter.new.starter.NewAutoConfiguration
```

## 4. AutoConfiguration

```java
package tech.ruslo.starter.xxx.starter;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import tech.ruslo.yml.expander.YmlPropertySourceFactory;

@AutoConfiguration
@ComponentScan
@PropertySource(value = "classpath:new-starter.yml", factory = YmlPropertySourceFactory.class)
public class NewAutoConfiguration {
}
```

## 5. application.yml (или .yml)

```yaml
new:
  starter:
    enabled: true
    timeout: 5000
```

## 6. README.md

Краткое описание: что делает стартер, какие свойства, какие бины.

## 7. Зарегистрировать в settings.gradle.kts

```kotlin
include("starter:technology")
include("starter:technology:new-starter")
```

## 8. Зависимость в application

```kotlin
implementation(project(":starter:technology:new-starter"))
```

## 9. Тестовая стратегия

- **Smoke-тест**: `@SpringBootTest(classes = NewAutoConfiguration.class)` + `contextLoads()`
- **Unit-тесты**: `@Nested class` в CamelCase, AssertJ + Mockito
- **Мокаем только границы**: внешние клиенты, репозитории
- **Внутреннее живьём**: `NewService` тестируется как реальный Spring-бин

## 10. Чеклист

- [ ] Структура папок соответствует шаблону
- [ ] `AutoConfiguration.imports` содержит полный путь к классу
- [ ] `@PropertySource` с `YmlPropertySourceFactory` для `.yml` конфигурации
- [ ] `application.yml` содержит default-значения свойств
- [ ] `NewProperties` с `@ConfigurationProperties`
- [ ] Smoke-тест проверяет инициализацию контекста
- [ ] Unit-тесты с `@Nested class CamelCase`
- [ ] Сборка зелёная