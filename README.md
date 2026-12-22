# Ruslo

Приложение для общения. Вдохновение — Discord вместе с Guilded.

## Запуск

### Backend

```bash
docker compose -f docker-compose.local.yml up
```

### Frontend

```bash
cd ui && npm.cmd install && npm.cmd run dev
```

## Документация

| Файл | О чём |
|------|-------|
| [AGENTS.md](AGENTS.md) | Команды, ограничения, навигация по документации |
| [docs/architecture.md](docs/architecture.md) | Слои, пакеты, DTO/Entity |
| [docs/backend.md](docs/backend.md) | Дизайн API, транзакции, надёжность |
| [docs/testing.md](docs/testing.md) | Паттерны тестов, именование |
| [docs/deployment.md](docs/deployment.md) | Docker, docker-compose |
| [docs/domain.md](docs/domain.md) | Сущности, бизнес-правила |
| [docs/security.md](docs/security.md) | JWT, пароли, авторизация |