# Herd Manager MVP

Модуль импорта и обработки данных для системы управления стадом.

## Быстрый старт

### 1. Запуск базы данных

```bash
docker-compose up -d
```

### 2. Сборка проекта

```bash
mvn clean install
```

### 3. Запуск приложения

```bash
mvn spring-boot:run
```

Приложение будет доступно на http://localhost:8080

## API

### Импорт файлов

**POST** `/api/import/file`

Параметры:
- `file` - CSV файл
- `type` - тип данных (`animals` или `events`)

Пример животных (CSV):
```csv
animal_id,rfid,birth_date,sex,breed
A001,RF123,2021-03-01,F,HOLSTEIN
A002,RF124,2021-04-15,F,HOLSTEIN
```

Пример событий (CSV):
```csv
animal_id,event_type,event_date,value
A001,INSEMINATION,2025-01-10,AI_OPERATOR_1
A001,MILK_RECORD,2025-01-11,32.5
```

### Получение статуса импорта

**GET** `/api/import/{batchId}`

### Карточка животного

**GET** `/api/animals/{id}`

### Список всех животных

**GET** `/api/animals`

## Архитектура

- **Domain Layer**: Animal, Event, HerdDecision, Alert
- **Infrastructure Layer**: Parser, Repositories, API
- **Application Layer**: Import Services

## Технологический стек

- Java 21
- Spring Boot 3.2
- PostgreSQL 15
- Flyway (миграции БД)
- Lombok
- OpenCSV (парсинг CSV)
- Apache POI (парсинг Excel - в планах)

## Тестирование

Создайте тестовый CSV файл и загрузите через API или UI.

## Лицензия

Proprietary
