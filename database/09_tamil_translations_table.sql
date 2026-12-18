USE accessible_navigation;

CREATE TABLE IF NOT EXISTS node_translations (
  node_id VARCHAR(64) PRIMARY KEY,
  english_label VARCHAR(160) NOT NULL,
  tamil_label VARCHAR(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
  CONSTRAINT fk_trans_node FOREIGN KEY (node_id) REFERENCES graph_nodes(id) ON DELETE CASCADE
);
