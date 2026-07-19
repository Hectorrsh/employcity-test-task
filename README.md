# Spring PetClinic REST API Tests

API-тесты для Spring PetClinic REST.

## Стек

- Java 17
- Spring Boot
- Gradle 8.0
- JUnit 5
- RestAssured
- AssertJ
- Allure
- Testcontainers

## Покрытие

- health-check `/actuator/health`;
- CRUD-flow для owner;
- негативное создание owner с невалидными данными.

## Запуск

Требования:

- Java 17;
- запущенный Docker Desktop.

Запустить все тесты:

```bash
./gradlew clean test
```

Testcontainers автоматически поднимает `springcommunity/spring-petclinic-rest`, ждёт готовности приложения и передаёт тестам динамический base URL.
Отдельно запускать Spring PetClinic REST не требуется: приложение автоматически поднимается через Testcontainers.

## Allure

Открыть локальный отчёт:

```bash
./gradlew allureServe
```

Сгенерировать статический отчёт:

```bash
./gradlew allureReport
```

## Дополнительно

Для всех запросов включено request/response logging.