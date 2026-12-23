# Второе ДЗ

Учебный Java-проект (Apache Maven, JDK 17, JUnit 5) с многоэтапной сборкой в Docker и автоматической публикацией образа в **GitHub Container Registry (GHCR)** через **GitHub Actions**.

Приложение запускает встроенный HTTP-сервер на порту `8080` с эндпоинтом `/health` для проверки работоспособности контейнера.

---

## Структура проекта

- `pom.xml` — конфигурация сборки Maven (Java 17, JUnit 5, `maven-jar-plugin`, `maven-surefire-plugin`).
- `src/main/java/com/example/app/Main.java` — точка входа, HTTP-сервер на порту `8080` (`GET /health`).
- `src/test/java/com/example/app/MainTest.java` — модульный тест.
- `Dockerfile` — многоэтапная сборка (build-stage на `maven:3.9-eclipse-temurin-17`, runtime-stage на `eclipse-temurin:17-jre-alpine`).
- `.github/workflows/ci-cd.yml` — CI/CD пайплайн: сборка и тесты, кэширование Maven, публикация JAR-артефакта, сборка и отправка Docker-образа в GHCR.

---

## Используемый Registry и теги образа

- **Registry:** GitHub Container Registry (`ghcr.io`)
- **Образ:** `ghcr.io/grouscrotz/cicd_pr2`
- **Теги:**
  - `sha-<commit>` (например, `sha-2e61e71`) — неизменяемый тег с коротким хэшем Git-коммита для однозначной идентификации версии и возможности отката.
  - `latest` — указатель на актуальную сборку из ветки `main` для удобного запуска.

Оба тега указывают на один и тот же собранный образ (одинаковый digest).

---

## Как скачать и запустить опубликованный образ

### 1. Скачивание образа из GHCR
По актуальному тегу:
```bash
docker pull ghcr.io/grouscrotz/cicd_pr2:latest
```
Или по конкретному коммиту:
```bash
docker pull ghcr.io/grouscrotz/cicd_pr2:sha-2e61e71
```

### 2. Запуск контейнера
```bash
docker run -d --name cicd_pr2 -p 8080:8080 ghcr.io/grouscrotz/cicd_pr2:latest
```

### 3. Проверка работы приложения
```bash
docker ps
curl -i http://localhost:8080/health
```
Ожидаемый ответ:
```http
HTTP/1.1 200 OK
Content-type: application/json

{"status":"ok","service":"cicd_pr2"}
```

### 4. Остановка и удаление контейнера
```bash
docker rm -f cicd_pr2
```

---

## Локальная сборка образа (опционально)

```bash
docker build -t cicd_pr2:local .
docker run -d --rm --name cicd_pr2_local -p 8080:8080 cicd_pr2:local
curl -i http://localhost:8080/health
docker stop cicd_pr2_local
```