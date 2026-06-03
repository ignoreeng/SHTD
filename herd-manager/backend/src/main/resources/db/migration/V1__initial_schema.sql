-- Таблица хозяйств
CREATE TABLE farms (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) UNIQUE NOT NULL,
    address TEXT,
    phone VARCHAR(50),
    email VARCHAR(255),
    inn VARCHAR(20),
    kpp VARCHAR(20),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Таблица пользователей
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE,
    full_name VARCHAR(255),
    phone VARCHAR(50),
    position VARCHAR(100),
    role VARCHAR(50) NOT NULL DEFAULT 'OPERATOR',
    farm_id BIGINT REFERENCES farms(id),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    last_login_at TIMESTAMP,
    device_id VARCHAR(255)
);

-- Таблица ферм (производственных площадок)
CREATE TABLE dairy_farms (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    farm_id BIGINT NOT NULL REFERENCES farms(id),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (farm_id, code)
);

-- Таблица корпусов
CREATE TABLE buildings (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    dairy_farm_id BIGINT NOT NULL REFERENCES dairy_farms(id),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (dairy_farm_id, code)
);

-- Таблица секций
CREATE TABLE sections (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    building_id BIGINT NOT NULL REFERENCES buildings(id),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (building_id, code)
);

-- Таблица групп животных
CREATE TABLE animal_groups (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    section_id BIGINT NOT NULL REFERENCES sections(id),
    group_type VARCHAR(100),
    capacity INTEGER,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (section_id, code)
);

-- Таблица животных
CREATE TABLE animals (
    id BIGSERIAL PRIMARY KEY,
    internal_id VARCHAR(50) UNIQUE NOT NULL,
    ear_tag VARCHAR(100),
    rfid VARCHAR(100),
    farm_number VARCHAR(50),
    name VARCHAR(100),
    species VARCHAR(50) NOT NULL,
    breed VARCHAR(100),
    female BOOLEAN NOT NULL,
    birth_date DATE NOT NULL,
    origin TEXT,
    mother_id BIGINT REFERENCES animals(id),
    father_id BIGINT REFERENCES animals(id),
    genetic_data JSONB,
    reproductive_status VARCHAR(50) NOT NULL,
    culled BOOLEAN NOT NULL DEFAULT FALSE,
    cull_date DATE,
    cull_reason VARCHAR(255),
    group_id BIGINT REFERENCES animal_groups(id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Индексы для животных
CREATE INDEX idx_animals_species ON animals(species);
CREATE INDEX idx_animals_reproductive_status ON animals(reproductive_status);
CREATE INDEX idx_animals_culled ON animals(culled);
CREATE INDEX idx_animals_group_id ON animals(group_id);
CREATE INDEX idx_animals_birth_date ON animals(birth_date);
CREATE INDEX idx_animals_ear_tag ON animals(ear_tag);
CREATE INDEX idx_animals_rfid ON animals(rfid);

-- Таблица истории репродуктивных статусов
CREATE TABLE reproductive_status_history (
    id BIGSERIAL PRIMARY KEY,
    animal_id BIGINT NOT NULL REFERENCES animals(id) ON DELETE CASCADE,
    previous_status VARCHAR(50),
    new_status VARCHAR(50) NOT NULL,
    event_date DATE NOT NULL,
    reason TEXT,
    user_id BIGINT REFERENCES users(id),
    data_source VARCHAR(50),
    event_id BIGINT,
    metadata JSONB,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Индексы для истории статусов
CREATE INDEX idx_status_history_animal_id ON reproductive_status_history(animal_id);
CREATE INDEX idx_status_history_event_date ON reproductive_status_history(event_date);
CREATE INDEX idx_status_history_new_status ON reproductive_status_history(new_status);

-- Таблица событий
CREATE TABLE events (
    id BIGSERIAL PRIMARY KEY,
    event_type VARCHAR(50) NOT NULL,
    animal_id BIGINT REFERENCES animals(id),
    group_id BIGINT REFERENCES animal_groups(id),
    event_date_time TIMESTAMP NOT NULL,
    description TEXT,
    user_id BIGINT REFERENCES users(id),
    data_source VARCHAR(50) NOT NULL DEFAULT 'MANUAL',
    data JSONB,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION,
    synced BOOLEAN NOT NULL DEFAULT FALSE,
    synced_at TIMESTAMP,
    cloud_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Индексы для событий
CREATE INDEX idx_events_animal_id ON events(animal_id);
CREATE INDEX idx_events_event_type ON events(event_type);
CREATE INDEX idx_events_event_date_time ON events(event_date_time);
CREATE INDEX idx_events_synced ON events(synced);

-- Таблица препаратов
CREATE TABLE drugs (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) UNIQUE,
    manufacturer VARCHAR(255),
    drug_type VARCHAR(100),
    unit VARCHAR(50),
    milk_withdrawal_days INTEGER,
    meat_withdrawal_days INTEGER,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Таблица протоколов
CREATE TABLE protocols (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) UNIQUE NOT NULL,
    description TEXT,
    protocol_type VARCHAR(100),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    farm_id BIGINT REFERENCES farms(id),
    created_by BIGINT REFERENCES users(id),
    created_at DATE,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Таблица шагов протоколов
CREATE TABLE protocol_steps (
    id BIGSERIAL PRIMARY KEY,
    protocol_id BIGINT NOT NULL REFERENCES protocols(id) ON DELETE CASCADE,
    step_number INTEGER NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    trigger_condition JSONB,
    due_days INTEGER,
    task_type VARCHAR(100),
    task_description TEXT,
    drug_id BIGINT REFERENCES drugs(id),
    drug_dosage VARCHAR(100),
    status_transition VARCHAR(50),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (protocol_id, step_number)
);

-- Индексы для шагов протоколов
CREATE INDEX idx_protocol_steps_protocol_id ON protocol_steps(protocol_id);

-- Таблица задач
CREATE TABLE tasks (
    id BIGSERIAL PRIMARY KEY,
    task_number VARCHAR(50) UNIQUE NOT NULL,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    priority INTEGER NOT NULL DEFAULT 3,
    status VARCHAR(50) NOT NULL DEFAULT 'PENDING',
    animal_id BIGINT REFERENCES animals(id),
    group_id BIGINT REFERENCES animal_groups(id),
    assigned_to BIGINT NOT NULL REFERENCES users(id),
    created_by BIGINT REFERENCES users(id),
    due_date DATE NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    completed_at TIMESTAMP,
    completed_by BIGINT REFERENCES users(id),
    completion_comment TEXT,
    protocol_id BIGINT REFERENCES protocols(id),
    protocol_step_id BIGINT REFERENCES protocol_steps(id),
    source_type VARCHAR(50),
    synced BOOLEAN NOT NULL DEFAULT FALSE,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Индексы для задач
CREATE INDEX idx_tasks_assigned_to ON tasks(assigned_to);
CREATE INDEX idx_tasks_status ON tasks(status);
CREATE INDEX idx_tasks_due_date ON tasks(due_date);
CREATE INDEX idx_tasks_animal_id ON tasks(animal_id);
CREATE INDEX idx_tasks_synced ON tasks(synced);

-- Комментарии к таблицам
COMMENT ON TABLE animals IS 'Карточки животных - основная сущность системы';
COMMENT ON COLUMN animals.reproductive_status IS 'Текущий репродуктивный статус животного';
COMMENT ON TABLE reproductive_status_history IS 'История изменений репродуктивных статусов';
COMMENT ON TABLE events IS 'Все события в системе';
COMMENT ON TABLE protocols IS 'Протоколы воспроизводства (Ovsynch, Presynch и т.д.)';
COMMENT ON TABLE tasks IS 'Задачи для сотрудников';
