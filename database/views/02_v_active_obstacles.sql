USE accessible_navigation;

CREATE OR REPLACE VIEW v_active_obstacles AS
SELECT id, location, corridor_id, obstacle_type, severity, reported_at, details
FROM obstacles
WHERE blocked = TRUE;
