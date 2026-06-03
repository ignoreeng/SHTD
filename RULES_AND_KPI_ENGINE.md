# HERD MANAGER - BUSINESS RULES & KPI ENGINE

## Статус проекта: 65% архитектурной готовности

Реализованы ключевые бизнес-движки системы управления стадом.

## Реализованные компоненты

### 1. Rule Engine (Движок бизнес-правил)

**Пакет:** `com.herdmanager.rules.engine`

Основные классы:
- `BusinessRule` - модель правила (условие + действие)
- `RuleEngine` - движок выполнения правил
- `RuleCondition` - интерфейс условий
- `RuleAction` - интерфейс действий
- `RuleExecutionResult` - результат выполнения

**Принцип работы:**
```java
// Правило = Условие + Действие
if (condition.evaluate(animalId)) {
    action.execute(animalId);
}
```

### 2. Reproduction Rules (Правила воспроизводства)

**Пакет:** `com.herdmanager.rules.reproduction`

Реализованные правила:

1. **Проверка стельности через 28 дней**
   - Условие: `DaysAfterInseminationCondition(28)`
   - Действие: `CreatePregnancyCheckTaskAction`
   - Автоматическое создание задачи на диагностику стельности

2. **Риск бесплодия при длительном сервис-периоде**
   - Условие: `NotInseminatedAfterCalvingCondition(120)`
   - Действие: `AddToInfertilityRiskAction`
   - Добавление в группу риска при отсутствии осеменения через 120 дней после отела

**Конфигурация:** `ReproductionRulesConfig` регистрирует правила при старте приложения.

### 3. KPI Engine (Расчет показателей воспроизводства)

**Пакет:** `com.herdmanager.kpi`

Модели:
- `ReproductionKpi` - все основные показатели воспроизводства

Показатели:
- Pregnancy Rate (%)
- Conception Rate (%)
- Heat Detection Rate (%)
- Service Rate (%)
- Days Open (дни)
- Calving Interval (дни)
- Pregnancy Loss Rate (%)
- Services Per Conception
- Age At First Calving (месяцы)

Сервис: `ReproductionKpiService` - автоматический расчет KPI за период.

### 4. Economic Engine (Экономика животного)

**Пакет:** `com.herdmanager.economic`

Модели:
- `AnimalEconomics` - P&L на уровне животного

Структура экономики:

**Доходы:**
- Продажа молока
- Продажа телят
- Реализация животного

**Расходы:**
- Корма
- Лечение
- Воспроизводство
- Содержание (труд)
- Прочие

**Результат:**
- Валовая прибыль
- Рентабельность (%)
- Себестоимость литра молока
- Убыток от длительного сервис-периода

Сервис: `AnimalEconomicService` - расчет экономики за период.

## Архитектурные принципы

### 1. Репродуктивный статус как центр системы

Все правила, задачи, KPI и экономика строятся вокруг репродуктивного статуса животного.

### 2. Событийная модель

Каждое изменение статуса фиксируется как событие с полной историей.

### 3. Автоматизация через правила

Задачи создаются автоматически на основе бизнес-правил, а не вручную.

### 4. Экономика на уровне животного

Каждое животное имеет собственный P&L для принятия управленческих решений.

## Примеры использования

### Выполнение правил для животного

```java
List<RuleExecutionResult> results = ruleEngine.executeRulesForAnimal(animalId);

for (RuleExecutionResult result : results) {
    if (result.isExecuted()) {
        log.info("Rule executed: {}", result.getRuleName());
    }
}
```

### Расчет KPI воспроизводства

```java
ReproductionKpi kpi = reproductionKpiService.calculateReproductionKpi(
    LocalDate.now().minusMonths(1),
    LocalDate.now()
);

log.info("Pregnancy Rate: {}%", kpi.getPregnancyRate());
log.info("Days Open: {}", kpi.getDaysOpen());
```

### Расчет экономики животного

```java
AnimalEconomics economics = animalEconomicService.calculateAnimalEconomics(
    animalId,
    LocalDate.now().minusMonths(1),
    LocalDate.now()
);

log.info("Gross Profit: {} RUB", economics.getGrossProfit());
log.info("Milk Cost Per Liter: {} RUB", economics.getMilkCostPerLiter());
```

## Расширение системы

### Добавление нового правила

1. Создать условие (реализовать `RuleCondition`):
```java
public class CustomCondition implements RuleCondition {
    @Override
    public boolean evaluate(Long animalId, Map<String, Object> context) {
        // Логика проверки
    }
}
```

2. Создать действие (реализовать `RuleAction`):
```java
public class CustomAction implements RuleAction {
    @Override
    public void execute(Long animalId, Map<String, Object> context) {
        // Логика выполнения
    }
}
```

3. Зарегистрировать правило в конфигураторе:
```java
BusinessRule rule = BusinessRule.builder()
    .id("CUSTOM_RULE_ID")
    .name("Название правила")
    .condition(new CustomCondition())
    .action(new CustomAction())
    .category(BusinessRule.RuleCategory.REPRODUCTION)
    .priority(10)
    .active(true)
    .build();

ruleEngine.registerRule(rule);
```

## Следующие шаги

### Sprint 2 (Ветеринария и производство)
- Veterinary Domain (лечения, диагнозы, вакцинации)
- Weight Domain (взвешивания, привесы)
- Milk Domain (удои, анализ молока)

### Sprint 3 (Кормление и экономика)
- Feeding Domain (рационы, кормосмеси, выдача)
- Economic Engine 2.0 (агрегация по группам, фермам, холдингу)
- KPI Dashboard (управленческие дашборды)

### Sprint 4 (Интеграции и аудит)
- Integration Domain (API, оборудование, внешние системы)
- Risk Engine 2.0 (прогнозирование рисков)
- Audit Engine (журнал изменений)

### Sprint 5 (API и мобильное приложение)
- REST API v1
- Authentication & Authorization
- Mobile API

## Готовность к AI

Архитектура готова к внедрению AI-моделей:
- Все данные хранятся с timestamp и источниками
- История событий не удаляется
- Risk Engine предоставляет базовые метрики
- Экономические показатели рассчитываются автоматически

AI-модели смогут использовать существующие бизнес-правила как базовый слой для принятия решений.

## Ключевые метрики проекта

- **Сущности домена:** 33
- **Бизнес-правила:** 3 (с возможностью расширения)
- **KPI воспроизводства:** 9
- **Экономические показатели:** 15+
- **Архитектурная готовность:** ~65%
