USE accessible_navigation;

CREATE OR REPLACE VIEW v_user_journey_summary AS
SELECT
  u.id AS user_id,
  CONCAT(u.first_name, ' ', u.last_name) AS full_name,
  COUNT(h.id) AS total_trips,
  COALESCE(SUM(h.distance_meters), 0) AS total_distance_meters
FROM users u
LEFT JOIN navigation_history h ON u.id = h.user_id
GROUP BY u.id, u.first_name, u.last_name;
