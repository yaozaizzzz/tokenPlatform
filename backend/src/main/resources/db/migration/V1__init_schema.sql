CREATE TABLE tp_user (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, username VARCHAR(64) NOT NULL UNIQUE, password_hash VARCHAR(255) NOT NULL,
 display_name VARCHAR(128), email VARCHAR(255), department VARCHAR(128), role VARCHAR(32) NOT NULL, status VARCHAR(32) NOT NULL,
 last_login_at DATETIME(6), created_at DATETIME(6) NOT NULL, updated_at DATETIME(6) NOT NULL
);
CREATE TABLE tp_project (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, project_code VARCHAR(64) NOT NULL UNIQUE, project_name VARCHAR(128) NOT NULL,
 description VARCHAR(1000), owner_user_id BIGINT NOT NULL, monthly_token_limit BIGINT NOT NULL DEFAULT 0,
 monthly_cost_limit DECIMAL(20,8) NOT NULL DEFAULT 0, currency VARCHAR(16) NOT NULL DEFAULT 'CNY', status VARCHAR(32) NOT NULL,
 created_at DATETIME(6) NOT NULL, updated_at DATETIME(6) NOT NULL, CONSTRAINT fk_project_owner FOREIGN KEY(owner_user_id) REFERENCES tp_user(id)
);
CREATE TABLE tp_project_member (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, project_id BIGINT NOT NULL, user_id BIGINT NOT NULL, member_role VARCHAR(32) NOT NULL,
 created_at DATETIME(6) NOT NULL, UNIQUE KEY uk_project_member(project_id,user_id),
 CONSTRAINT fk_member_project FOREIGN KEY(project_id) REFERENCES tp_project(id), CONSTRAINT fk_member_user FOREIGN KEY(user_id) REFERENCES tp_user(id)
);
CREATE TABLE tp_api_key (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, key_name VARCHAR(128) NOT NULL, key_prefix VARCHAR(32) NOT NULL, key_hash VARCHAR(255) NOT NULL UNIQUE,
 project_id BIGINT NOT NULL, created_by BIGINT NOT NULL, monthly_token_limit BIGINT NOT NULL DEFAULT 0,
 monthly_cost_limit DECIMAL(20,8) NOT NULL DEFAULT 0, rpm_limit INT NOT NULL DEFAULT 60, concurrency_limit INT NOT NULL DEFAULT 10,
 expires_at DATETIME(6), last_used_at DATETIME(6), status VARCHAR(32) NOT NULL, created_at DATETIME(6) NOT NULL, updated_at DATETIME(6) NOT NULL,
 INDEX idx_key_prefix(key_prefix), CONSTRAINT fk_key_project FOREIGN KEY(project_id) REFERENCES tp_project(id), CONSTRAINT fk_key_user FOREIGN KEY(created_by) REFERENCES tp_user(id)
);
CREATE TABLE tp_model (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, model_code VARCHAR(128) NOT NULL UNIQUE, display_name VARCHAR(128) NOT NULL, provider VARCHAR(64) NOT NULL,
 model_type VARCHAR(32) NOT NULL, context_window BIGINT, max_output_tokens BIGINT,
 input_price_per_million DECIMAL(20,8) NOT NULL DEFAULT 0, output_price_per_million DECIMAL(20,8) NOT NULL DEFAULT 0,
 currency VARCHAR(16) NOT NULL DEFAULT 'CNY', enabled BOOLEAN NOT NULL DEFAULT TRUE, created_at DATETIME(6) NOT NULL, updated_at DATETIME(6) NOT NULL
);
CREATE TABLE tp_model_channel (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, model_id BIGINT NOT NULL, channel_code VARCHAR(64) NOT NULL UNIQUE, channel_name VARCHAR(128) NOT NULL,
 provider_model_name VARCHAR(255) NOT NULL, base_url VARCHAR(512), api_key_ciphertext TEXT, api_key_masked VARCHAR(64), priority INT NOT NULL DEFAULT 100,
 weight INT NOT NULL DEFAULT 100, max_concurrency INT NOT NULL DEFAULT 10, timeout_seconds INT NOT NULL DEFAULT 300, retry_count INT NOT NULL DEFAULT 2,
 health_status VARCHAR(32) NOT NULL, enabled BOOLEAN NOT NULL DEFAULT TRUE, last_check_at DATETIME(6), created_at DATETIME(6) NOT NULL, updated_at DATETIME(6) NOT NULL,
 CONSTRAINT fk_channel_model FOREIGN KEY(model_id) REFERENCES tp_model(id)
);
CREATE TABLE tp_project_model (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, project_id BIGINT NOT NULL, model_id BIGINT NOT NULL, enabled BOOLEAN NOT NULL DEFAULT TRUE, created_at DATETIME(6) NOT NULL,
 UNIQUE KEY uk_project_model(project_id,model_id), CONSTRAINT fk_pm_project FOREIGN KEY(project_id) REFERENCES tp_project(id), CONSTRAINT fk_pm_model FOREIGN KEY(model_id) REFERENCES tp_model(id)
);
CREATE TABLE tp_model_alias (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, alias_code VARCHAR(128) NOT NULL, model_id BIGINT NOT NULL, project_id BIGINT,
 enabled BOOLEAN NOT NULL DEFAULT TRUE, created_at DATETIME(6) NOT NULL, updated_at DATETIME(6) NOT NULL,
 UNIQUE KEY uk_alias_project(alias_code,project_id), INDEX idx_alias(alias_code), CONSTRAINT fk_alias_model FOREIGN KEY(model_id) REFERENCES tp_model(id), CONSTRAINT fk_alias_project FOREIGN KEY(project_id) REFERENCES tp_project(id)
);
CREATE TABLE tp_request_log (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, request_id VARCHAR(64) NOT NULL UNIQUE, trace_id VARCHAR(64), api_key_id BIGINT, project_id BIGINT,
 model_id BIGINT, channel_id BIGINT, requested_model VARCHAR(128), actual_model VARCHAR(128), stream BOOLEAN NOT NULL DEFAULT FALSE,
 prompt_tokens BIGINT NOT NULL DEFAULT 0, completion_tokens BIGINT NOT NULL DEFAULT 0, total_tokens BIGINT NOT NULL DEFAULT 0,
 input_cost DECIMAL(20,8) NOT NULL DEFAULT 0, output_cost DECIMAL(20,8) NOT NULL DEFAULT 0, total_cost DECIMAL(20,8) NOT NULL DEFAULT 0,
 input_unit_price DECIMAL(20,8) NOT NULL DEFAULT 0, output_unit_price DECIMAL(20,8) NOT NULL DEFAULT 0,
 currency VARCHAR(16), latency_ms BIGINT, first_token_latency_ms BIGINT, http_status INT, status VARCHAR(32) NOT NULL,
 usage_source VARCHAR(32) NOT NULL DEFAULT 'UNKNOWN', error_code VARCHAR(128), error_message VARCHAR(2000), client_ip VARCHAR(64),
 user_agent VARCHAR(1000), request_body_hash VARCHAR(128), created_at DATETIME(6) NOT NULL, completed_at DATETIME(6),
 INDEX idx_log_project(project_id,created_at), INDEX idx_log_key(api_key_id,created_at), INDEX idx_log_model(model_id,created_at),
 INDEX idx_log_status(status,created_at), INDEX idx_log_created(created_at)
);
CREATE TABLE tp_monthly_usage (
 id BIGINT PRIMARY KEY AUTO_INCREMENT, usage_month CHAR(6) NOT NULL, project_id BIGINT NOT NULL, api_key_id BIGINT,
 model_id BIGINT, dimension_key VARCHAR(255) NOT NULL, request_count BIGINT NOT NULL DEFAULT 0, success_count BIGINT NOT NULL DEFAULT 0,
 failed_count BIGINT NOT NULL DEFAULT 0, prompt_tokens BIGINT NOT NULL DEFAULT 0, completion_tokens BIGINT NOT NULL DEFAULT 0,
 total_tokens BIGINT NOT NULL DEFAULT 0, total_cost DECIMAL(20,8) NOT NULL DEFAULT 0, currency VARCHAR(16) NOT NULL, updated_at DATETIME(6) NOT NULL,
 UNIQUE KEY uk_monthly_dimension(usage_month,dimension_key), INDEX idx_usage_project(usage_month,project_id)
);

