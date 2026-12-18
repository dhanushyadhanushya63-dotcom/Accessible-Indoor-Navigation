USE accessible_navigation;

CREATE OR REPLACE VIEW v_ada_compliant_rooms AS
SELECT n.id, n.name, n.category, t.tamil_label, n.floor_level
FROM graph_nodes n
LEFT JOIN node_translations t ON n.id = t.node_id
WHERE n.accessible = TRUE AND n.has_stairs = FALSE;
