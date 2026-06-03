# Herd Manager - Domain Model

## Статистика доменной модели

**Всего сущностей:** 33 Java-класса

### По доменам:

#### 1. Animal Core (5)
- `Animal` - основное животное
- `AnimalType` - тип животного
- `AnimalSex` - пол
- `Breed` - порода
- `Origin` - происхождение

#### 2. Reproduction (10)
- `ReproductiveStatus` - репродуктивный статус (настраиваемый)
- `ReproductiveStatusHistory` - история статусов
- `Lactation` - лактация
- `LactationStatus` - статус лактации
- `Insemination` - осеменение
- `InseminationResult` - результат осеменения
- `SemenType` - тип семени
- `DiagnosisMethod` - метод диагностики
- `Pregnancy` - стельность
- `PregnancyStatus` - статус стельности
- `Calving` - отел
- `CalfSex` - пол теленка

#### 3. Production (6)
- `MilkRecord` - запись удоя
- `MilkSource` - источник данных о молоке
- `WeightRecord` - запись веса
- `WeightSource` - источник данных о весе
- `WeightCategory` - категория взвешивания

#### 4. Veterinary (7)
- `Diagnosis` - диагноз
- `DiseaseCategory` - категория заболевания
- `DiagnosisStatus` - статус диагноза
- `Outcome` - исход
- `Treatment` - лечение
- `AdministrationRoute` - способ введения
- `Vaccination` - вакцинация

#### 5. Timeline (1)
- `AnimalTimeline` - временная шкала животного

#### 6. Economics (1)
- `AnimalEconomics` - экономика животного (P&L)

#### 7. Risk (2)
- `RiskScore` - оценка рисков
- `RiskLevel` - уровень риска

#### 8. Analytics (1)
- `KpiSnapshot` - снимок KPI фермы

#### 9. Integration (6)
- `IntegrationSource` - источник интеграции
- `IntegrationType` - тип интеграции
- `IntegrationStatus` - статус интеграции
- `IntegrationLog` - журнал интеграции
- `OperationType` - тип операции
- `IntegrationJobStatus` - статус задачи

## Ключевые принципы архитектуры

### 1. Репродуктивный статус - центр системы
Все процессы строятся вокруг `ReproductiveStatus`:
- Генерация задач
- Ветеринарные мероприятия
- Аналитика и KPI
- Экономические расчеты

### 2. Полная история изменений
- `ReproductiveStatusHistory` - все переходы статусов
- `Event` - все события
- `AnimalTimeline` - агрегированная лента событий
- Удаление данных запрещено

### 3. Разделение записи и чтения
- Сущности для операционной работы (Insemination, Pregnancy, Calving)
- Сущности для аналитики (KpiSnapshot, AnimalEconomics)

### 4. AI-готовность
- `RiskScore` - оценка рисков для ML-моделей
- Полная история всех событий
- Детальные параметры в JSONB полях

### 5. Мультихозяйственность
Все сущности связаны через цепочку:
```
Holding → Company → Farm → Building → Section → Group → Animal
```

### 6. Интеграционная шина
- `IntegrationSource` - настройка подключений
- `IntegrationLog` - аудит обменов
- Поддержка RabbitMQ/Kafka

## Следующие шаги разработки

### Sprint 1 - Репродуктивное ядро
- [x] Lactation Domain
- [x] Insemination Domain
- [x] Pregnancy Domain
- [x] Calving Domain

### Sprint 2 - Производство и ветеринария
- [x] Veterinary Domain
- [x] Weight Domain
- [x] Milk Domain

### Sprint 3 - Экономика и аналитика
- [x] Feeding Domain (требует доработки)
- [x] Economic Domain
- [x] KPI Domain

### Sprint 4 - Инфраструктура
- [x] Integration Domain
- [x] Risk Engine
- [ ] Audit Domain (требуется добавить)

### Sprint 5 - API и безопасность
- [ ] REST API v1
- [ ] Authentication
- [ ] Authorization
- [ ] Mobile API

## Запрещено до завершения доменной модели

- BI Dashboard
- Mobile UI
- AI модули
- Конструктор отчетов
- Внешние интеграции (кроме базовых)

Сначала должна быть завершена предметная модель. После этого можно безопасно строить любые интерфейсы и интеграции без последующих миграций ядра.
