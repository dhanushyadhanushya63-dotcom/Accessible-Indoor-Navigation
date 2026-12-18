USE accessible_navigation;

CREATE TABLE IF NOT EXISTS graph_nodes (
  id VARCHAR(64) PRIMARY KEY,
  name VARCHAR(160) NOT NULL,
  short_name VARCHAR(80) NOT NULL,
  category VARCHAR(80) NOT NULL,
  coord_x INT NOT NULL,
  coord_y INT NOT NULL,
  door_x INT NULL,
  door_y INT NULL,
  floor_level INT NOT NULL DEFAULT 0,
  accessible BOOLEAN NOT NULL DEFAULT TRUE,
  has_stairs BOOLEAN NOT NULL DEFAULT FALSE,
  corridor_id VARCHAR(64) NULL,
  description VARCHAR(500) NULL
);
