# Образовательная платформа

Веб-приложение на Spring Boot для управления образовательным контентом. Система предоставляет REST API для работы с курсами, уроками, модулями, викторинами, вопросами, пользователями, профилями, тегами, регистрациями, заданиями, вариантами ответов и отзывами.

## Необходимые условия
- Docker 24+
- (необязательно) Docker Compose 2+

## Архитектура проекта

Проект следует многослойной архитектуре:

- **Controllers** — REST API endpoints для обработки HTTP-запросов
- **DTO** — Data Transfer Objects для передачи данных между слоями
- **DAO** — Модели данных (JPA сущности с валидацией)
- **Exceptions** — Кастомные исключения для обработки ошибок
- **Repositories** — Слой доступа к данным (Spring Data JPA)
- **Services** — Бизнес-логика приложения с управлением транзакциями
- **Resources** — Конфигурационные файлы приложения

## Сборка и запуск с помощью Docker

Сборка образа:

```
docker build -t education-platform:latest .
```

Запустите контейнер (профиль по умолчанию: dev):

```
docker run --rm -p 8080:8080 -e SPRING_PROFILES_ACTIVE=dev education-platform:latest
```

При необходимости переопределите параметры JVM:

```
docker run --rm -p 8080:8080 -e JAVA_OPTS="-Xms256m -Xmx512m" education-platform:latest
```

При использовании docker-compose (пример файла compose существует в репозитории):

```
docker compose up -build
```


## Профили конфигурации

Приложение предоставляет следующие конфигурационные файлы:
- src/main/resources/application.yml
- src/main/resources/application-dev.yml
- src/main/resources/application-test.yml

Выберите профиль через env var:
- SPRING_PROFILES_ACTIVE=dev (по умолчанию в Dockerfile)
- SPRING_PROFILES_ACTIVE=test


## API Endpoints

Все REST API endpoints реализованы в контроллерах, расположенных в пакете `org.example.controller`. Ниже представлен обзор доступных endpoints:

- TagController: операции CRUD и вывода списка тегов. Примеры путей могут включать:
  - GET /api/tags
  - GET /api/tags/{id}
  - POST /api/tags
  - PUT /api/tags/{id}
  - DELETE /api/tags/{id}

- QuizController: управление викторинами и, возможно, связанными с ними вопросами.
  - GET /api/quizzes
  - GET /api/quizzes/{id}
  - POST /api/quizzes
  - PUT /api/quizzes/{id}
  - DELETE /api/quizzes/{id}

- UserController: управление пользователями и профилями.
  - GET /api/users
  - GET /api/users/{id}
  - POST /api/users
  - PUT /api/users/{id}
  - DELETE /api/users/{id}

- CourseController: управление курсами и связанными с ними модулями/уроками.
  - GET /api/courses
  - GET /api/courses/{id}
  - POST /api/courses
  - PUT /api/courses/{id}
  - DELETE /api/courses/{id}

- LessonController: управление уроками.
  - GET /api/lessons
  - GET /api/lessons/{id}
  - POST /api/lessons
  - PUT /api/lessons/{id}
  - DELETE /api/lessons/{id}

- ModuleController: управление модулями.
  - GET /api/modules
  - GET /api/modules/{id}
  - POST /api/modules
  - PUT /api/modules/{id}
  - DELETE /api/modules/{id}

- ProfileController: управление профилями пользователей.
  - GET /api/profiles
  - GET /api/profiles/{id}
  - POST /api/profiles
  - PUT /api/profiles/{id}
  - DELETE /api/profiles/{id}

- CategoryController: управление категориями.
  - GET /api/categories
  - GET /api/categories/{id}
  - POST /api/categories
  - PUT /api/categories/{id}
  - DELETE /api/categories/{id}

- QuestionController: управление вопросами.
  - GET /api/questions
  - GET /api/questions/{id}
  - POST /api/questions
  - PUT /api/questions/{id}
  - DELETE /api/questions/{id}

- AssignmentController: управление заданиями.
  - GET /api/assignments
  - GET /api/assignments/{id}
  - POST /api/assignments
  - PUT /api/assignments/{id}
  - DELETE /api/assignments/{id}

- EnrollmentController: управление регистрацией.
  - GET /api/enrollments
  - GET /api/enrollments/{id}
  - POST /api/enrollments
  - PUT /api/enrollments/{id}
  - DELETE /api/enrollments/{id}

- SubmissionController: управление заявками.
  - GET /api/submissions
  - GET /api/submissions/{id}
  - POST /api/submissions
  - PUT /api/submissions/{id}
  - DELETE /api/submissions/{id}

- AnswerOptionController: управление вариантами ответов.
  - GET /api/answer-options
  - GET /api/answer-options/{id}
  - POST /api/answer-options
  - PUT /api/answer-options/{id}
  - DELETE /api/answer-options/{id}

- CourseReviewController: управление отзывами о курсах.
  - GET /api/course-reviews
  - GET /api/course-reviews/{id}
  - POST /api/course-reviews
  - PUT /api/course-reviews/{id}
  - DELETE /api/course-reviews/{id}

- QuizSubmissionController: управление отправкой тестов.
  - GET /api/quiz-submissions
  - GET /api/quiz-submissions/{id}
  - POST /api/quiz-submissions
  - PUT /api/quiz-submissions/{id}
  - DELETE /api/quiz-submissions/{id}

## Локальная разработка

Для разработки без Docker:

**Сборка проекта:**

```
mvn clean package -DskipTests
```

**Запуск приложения:**

```
java -jar target/education-platform-1.0.0.jar --spring.profiles.active=dev
```

**Или через Maven:**

```
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Технологический стек

- Java 22
- Spring Boot 3.4.0
- Spring Data JPA
- PostgreSQL
- Hibernate 6.6.11
- Lombok
- Docker & Docker Compose
