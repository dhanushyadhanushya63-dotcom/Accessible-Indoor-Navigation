USE accessible_navigation;

CREATE TABLE IF NOT EXISTS navigation_history (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NULL,
  from_node VARCHAR(120) NOT NULL,
  to_node VARCHAR(120) NOT NULL,
  travel_mode VARCHAR(80) NOT NULL,
  distance_meters INT NOT NULL,
  estimated_time VARCHAR(40) NOT NULL,
  journey_date VARCHAR(80) NOT NULL,
  status VARCHAR(80) NOT NULL DEFAULT 'Completed',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_db_history_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);
