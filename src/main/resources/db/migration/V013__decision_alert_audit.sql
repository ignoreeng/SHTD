-- Таблица управленческих решений
CREATE TABLE herd_decision (
    id BIGSERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    category VARCHAR(100),
    animal_id BIGINT,
    animal_number VARCHAR(50),
    description TEXT,
    recommendation TEXT,
    economic_impact DECIMAL(15,2),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMP,
    is_accepted BOOLEAN DEFAULT FALSE,
    accepted_at TIMESTAMP,
    accepted_by VARCHAR(100),
    reason TEXT
);

CREATE INDEX idx_herd_decision_priority ON herd_decision(priority);
CREATE INDEX idx_herd_decision_animal ON herd_decision(animal_id);
CREATE INDEX idx_herd_decision_created ON herd_decision(created_at);
CREATE INDEX idx_herd_decision_type ON herd_decision(type);

-- Таблица предупреждений (Alerts)
CREATE TABLE alert (
    id BIGSERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    severity VARCHAR(20) NOT NULL,
    category VARCHAR(100),
    animal_id BIGINT,
    animal_number VARCHAR(50),
    farm_id BIGINT,
    group_id BIGINT,
    title VARCHAR(255) NOT NULL,
    message TEXT NOT NULL,
    recommended_action TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    acknowledged_at TIMESTAMP,
    acknowledged_by VARCHAR(100),
    is_resolved BOOLEAN DEFAULT FALSE,
    resolved_at TIMESTAMP,
    resolution_note TEXT,
    related_task_id BIGINT,
    related_decision_id BIGINT
);

CREATE INDEX idx_alert_severity ON alert(severity);
CREATE INDEX idx_alert_animal ON alert(animal_id);
CREATE INDEX idx_alert_farm ON alert(farm_id);
CREATE INDEX idx_alert_created ON alert(created_at);
CREATE INDEX idx_alert_type ON alert(type);
CREATE INDEX idx_alert_unresolved ON alert(is_resolved) WHERE is_resolved = FALSE;

-- Таблица аудита действий пользователей
CREATE TABLE audit_log (
    id BIGSERIAL PRIMARY KEY,
    timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    user_id VARCHAR(100) NOT NULL,
    user_name VARCHAR(255),
    action VARCHAR(50) NOT NULL,
    entity_type VARCHAR(100) NOT NULL,
    entity_id BIGINT,
    old_value JSONB,
    new_value JSONB,
    ip_address VARCHAR(45),
    user_agent TEXT,
    farm_id BIGINT,
    session_id VARCHAR(255),
    is_success BOOLEAN DEFAULT TRUE,
    error_message TEXT
);

CREATE INDEX idx_audit_log_timestamp ON audit_log(timestamp);
CREATE INDEX idx_audit_log_user ON audit_log(user_id);
CREATE INDEX idx_audit_log_entity ON audit_log(entity_type, entity_id);
CREATE INDEX idx_audit_log_action ON audit_log(action);
CREATE INDEX idx_audit_log_farm ON audit_log(farm_id);

-- Комментарии
COMMENT ON TABLE herd_decision IS 'Управленческие решения, сформированные системой автоматически';
COMMENT ON TABLE alert IS 'Система предупреждений и алертов';
COMMENT ON TABLE audit_log IS 'Журнал аудита действий пользователей';

COMMENT ON COLUMN herd_decision.type IS 'Тип решения (BREEDING_RECOMMENDATION, CULLING_RECOMMENDATION, etc.)';
COMMENT ON COLUMN herd_decision.priority IS 'Приоритет (CRITICAL, HIGH, MEDIUM, LOW, INFORMATIONAL)';
COMMENT ON COLUMN herd_decision.economic_impact IS 'Экономический эффект в рублях';

COMMENT ON COLUMN alert.severity IS 'Уровень серьезности (CRITICAL, HIGH, MEDIUM, LOW, INFO)';
COMMENT ON COLUMN alert.is_resolved IS 'Флаг разрешения предупреждения';

COMMENT ON COLUMN audit_log.old_value IS 'Старое значение в формате JSON';
COMMENT ON COLUMN audit_log.new_value IS 'Новое значение в формате JSON';
