---
name: deployment
description: Docker, CI/CD, YAML anchors, .dockerignore. Загружается при работе с деплоем.
---

# Deployment Patterns — Ruslo

## Docker

- Multi-stage builds: builder (JDK) → runtime (JRE)
- `.dockerignore` in root, excludes `.gradle/`, `build/`, `.idea/`
- No empty lines at end of files
- JRE-only runtime

## Docker Compose

- YAML anchors for repeating variables
- Single `app_network`
- `SERVICE_PORT` per service (8081=channel, 8082=gateway, 8083=server, 8084=user)
