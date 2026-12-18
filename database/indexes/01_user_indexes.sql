USE accessible_navigation;

CREATE INDEX idx_users_role_profile ON users (role, mobility_profile);
