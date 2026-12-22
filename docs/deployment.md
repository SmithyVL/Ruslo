# Деплой

## Docker

- Multi-stage сборки: builder (JDK) → runtime (JRE).
- `.dockerignore` в корне исключает `.gradle/`, `build/`, `.idea/`.
- Runtime — только JRE.
- Без пустых строк в конце файлов.

## Docker Compose

- Единая сеть `app_network`.
- `SERVICE_PORT` для каждого сервиса: 8081 (channel), 8082 (gateway), 8083 (server), 8084 (user).
- Секреты через `.env` (не коммитить): `JWT_KEY`, `SERVICE_DB_PASSWORD`.
- PostgreSQL: по одной БД на микросервис.