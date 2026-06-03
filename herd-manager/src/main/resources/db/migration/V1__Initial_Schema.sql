-- V1__Initial_Schema.sql
CREATE TABLE IF NOT EXISTS animals (
    id BIGSERIAL PRIMARY KEY,
    ear_tag VARCHAR(50) UNIQUE NOT NULL,
    rfid VARCHAR(50),
    birth_date DATE,
    sex VARCHAR(20) NOT NULL,
    breed VARCHAR(100),
    status VARCHAR(50) DEFAULT 'ACTIVE',
    farm_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS events (
    id BIGSERIAL PRIMARY KEY,
    animal_id BIGINT NOT NULL REFERENCES animals(id),
    event_type VARCHAR(50) NOT NULL,
    event_time TIMESTAMP NOT NULL,
    payload JSONB,
    source_system VARCHAR(100),
    batch_id VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS herd_decisions (
    id BIGSERIAL PRIMARY KEY,
    animal_id BIGINT,
    decision_type VARCHAR(50) NOT NULL,
    description TEXT,
    priority INTEGER DEFAULT 5,
    status VARCHAR(50) DEFAULT 'PENDING',
    rule_id VARCHAR(100),
    batch_id VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS alerts (
    id BIGSERIAL PRIMARY KEY,
    animal_id BIGINT,
    title VARCHAR(200) NOT NULL,
    message TEXT,
    level VARCHAR(20) NOT NULL,
    status VARCHAR(50) DEFAULT 'ACTIVE',
    rule_id VARCHAR(100),
    batch_id VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_animals_ear_tag ON animals(ear_tag);
CREATE INDEX idx_animals_farm_id ON animals(farm_id);
CREATE INDEX idx_events_animal_id ON events(animal_id);
CREATE INDEX idx_events_batch_id ON events(batch_id);
CREATE INDEX idx_decisions_animal_id ON herd_decisions(animal_id);
CREATE INDEX idx_decisions_status ON herd_decisions(status);
CREATE INDEX idx_alerts_animal_id ON alerts(animal_id);
CREATE INDEX idx_alerts_status ON alerts(status);
