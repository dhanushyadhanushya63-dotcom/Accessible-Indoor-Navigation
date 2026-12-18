USE accessible_navigation;

CREATE INDEX idx_nodes_floor_access ON graph_nodes (floor_level, accessible);
CREATE INDEX idx_edges_nodes_dist ON graph_edges (from_node_id, to_node_id, distance_meters);
