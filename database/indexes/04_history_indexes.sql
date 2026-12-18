USE accessible_navigation;

CREATE INDEX idx_history_user_status ON navigation_history (user_id, status);
