USE accessible_navigation;

CREATE OR REPLACE VIEW v_accessible_edges AS
SELECT e.id, e.from_node_id, e.to_node_id, e.distance_meters, e.corridor_id
FROM graph_edges e
WHERE e.has_stairs = FALSE
  AND e.accessible = TRUE
  AND NOT EXISTS (
    SELECT 1 FROM obstacles o
    WHERE o.blocked = TRUE
      AND o.corridor_id = e.corridor_id
  );
