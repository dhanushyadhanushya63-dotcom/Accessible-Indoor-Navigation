USE accessible_navigation;

CREATE INDEX idx_obstacles_blocked_corridor ON obstacles (blocked, corridor_id, severity);
