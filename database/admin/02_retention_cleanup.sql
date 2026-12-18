USE accessible_navigation;

DELETE FROM accessibility_audit_logs WHERE logged_at < NOW() - INTERVAL 90 DAY;
