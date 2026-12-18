USE accessible_navigation;

CREATE TABLE IF NOT EXISTS graph_edges (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  from_node_id VARCHAR(64) NOT NULL,
  to_node_id VARCHAR(64) NOT NULL,
  distance_meters INT NOT NULL,
  accessible BOOLEAN NOT NULL DEFAULT TRUE,
  has_stairs BOOLEAN NOT NULL DEFAULT FALSE,
  corridor_id VARCHAR(64) NULL,
  CONSTRAINT fk_db_edge_from FOREIGN KEY (from_node_id) REFERENCES graph_nodes(id) ON DELETE CASCADE,
  CONSTRAINT fk_db_edge_to FOREIGN KEY (to_node_id) REFERENCES graph_nodes(id) ON DELETE CASCADE
);
