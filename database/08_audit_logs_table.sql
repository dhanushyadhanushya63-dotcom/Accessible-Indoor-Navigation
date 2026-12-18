USE accessible_navigation;

CREATE TABLE IF NOT EXISTS accessibility_audit_logs (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  entity_name VARCHAR(64) NOT NULL,
  entity_id VARCHAR(64) NOT NULL,
  action_type VARCHAR(40) NOT NULL,
  notes VARCHAR(300) NULL,
  logged_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
