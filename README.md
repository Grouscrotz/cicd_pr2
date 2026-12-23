# Второе ДЗ

Java-приложение (Maven + JDK 17) с многоэтапной сборкой в Docker и публикацией образа в GitHub Container Registry (GHCR) через GitHub Actions.

## Запуск опубликованного образа


docker pull ghcr.io/Grouscrotz/cicd_pr2:latest
docker run -d --name cicd_pr2 -p 8080:8080 ghcr.io/Grouscrotz/cicd_pr2:latest
curl -i http://localhost:8080/health