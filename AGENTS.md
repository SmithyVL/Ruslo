# Ruslo

Мессенджер-приложение. Backend — Java (Spring Boot), frontend — Vue.js 3.

## Команды

### Сборка и тесты

```bash
./gradlew :microservice:user-service:test       # тесты одного сервиса
./gradlew test                                  # все тесты
./gradlew build -x test                         # сборка без тестов
```

### Запуск

Backend и frontend — см. [README.md](README.md).

На Windows PowerShell npm запускается только через `npm.cmd` или `cmd /c "npm ..."` — `.ps1`-обёртка блокируется политикой выполнения.

## Структура

```
Ruslo/
├── microservice/          # 4 микросервиса: gateway, user, server, channel
├── libs/                  # DTO, интерфейсы клиентов, исключения, база
├── starter/               # Клиентские и технологические стартеры
├── ui/                    # Vue.js 3 + TypeScript + Vuetify
├── docs/                  # Документация проекта
└── buildSrc/              # Плагин сборки conventional-plugin
```

## Документация

- [docs/architecture.md](docs/architecture.md) — слои, пакеты, DTO/Entity.
- [docs/backend.md](docs/backend.md) — дизайн API, транзакции, надёжность.
- [docs/testing.md](docs/testing.md) — паттерны тестов, именование, моки.
- [docs/deployment.md](docs/deployment.md) — Docker, docker-compose.
- [docs/domain.md](docs/domain.md) — сущности, бизнес-правила.
- [docs/security.md](docs/security.md) — JWT, пароли, авторизация.