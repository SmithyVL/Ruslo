---
apply: always
mode: all
---

# Project — Quick Reference

## Стек

> **Заполняется при инициализации проекта** — см. `.gigacode/rules/session-management.md` — секция "Инициализация нового
> проекта".

## Agents (7)

> **Полная маршрутизация в `.gigacode/rules/routing-rules.md`** — Routing Table.

> **Общие правила поведения в `.gigacode/rules/agent-behavior.md`** — access control, project specificity, pre-result
> check.

## Agent Routing

> **Управление контекстом сессии** в `.gigacode/rules/session-management.md`.

> **Контекст** — `.gigacode/CONTEXT.md` (индекс), `.gigacode/CONTEXT-store/` (по веткам).

> **Проектная специфика** в `docs/` — backend, testing, architecture, deployment, domain, security.

## Правила работы

1. Использовать Agent tool для независимых задач (экономит контекст)
2. Дробить большие задачи на подзадачи через task-parallelism (`.gigacode/rules/task-parallelism.md`)
3. **Баланс контекста**: читать файлы когда они нужны для задачи
4. **Параллельная работа**: каждый агент пишет в свою папку `.gigacode/CONTEXT-store/<branch>/`
5. **Каскадная маршрутизация**: агент может делегировать другому (см. `.gigacode/rules/routing-rules.md`)
6. **Проектная специфика**: запрещена в agent/skill/rule файлах — только `docs/` и `CONTEXT-store/` (см.
   `.gigacode/rules/agent-behavior.md`)
7. **Pre-Result Check**: backend/frontend ОБЯЗАНЫ вызвать code-reviewer перед выдачей результата (см.
   `agent-behavior.md`)

## Session lifecycle

> **Начало/завершение сессии и инициализация проекта** в `.gigacode/agents/ai-engineer.md` — секция "Session Lifecycle".

> **Проектная специфика** в `docs/` — 6 файлов по доменам.

> **Автоматическая настройка нового проекта** — ai-engineer предлагает автоматическую настройку с дефолтными значениями
> (см. `.gigacode/rules/session-management.md`).

## Запрещённые команды

> **Полные правила** в `.gigacode/rules/prohibited-commands.md`.
