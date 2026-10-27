---
apply: always
name: delegation-tracking
description: Правило отслеживания цепочки делегирования — каждый агент вызывается только один раз в цепочке.
---

# Отслеживание цепочки делегирования

> **Правило:** Перед вызовом другого агента проверить — был ли он уже в `visited_agents`. Если да — вернуть результат
> текущему вызвавшему агенту, не вызывая повторно.

**Пример цепочки:**

```
ai-engineer → tech-lead (visited: [ai-engineer])
tech-lead → frontend-engineer (visited: [ai-engineer, tech-lead])
frontend-engineer → product-manager (visited: [ai-engineer, tech-lead, frontend-engineer])
product-manager → tech-lead? ❌ tech-lead уже в visited
    → product-manager возвращает результат frontend-engineer → tech-lead → ai-engineer
```

**Правило для всех агентов:**

1. Перед вызовом другого агента проверить — был ли он уже в `visited_agents`
2. Если да — вернуть результат текущему вызвавшему агенту, не вызывая повторно
3. Если нет — вызвать агента и добавить его в `visited_agents`
