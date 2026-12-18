USE accessible_navigation;

DROP PROCEDURE IF EXISTS sp_log_navigation_trip;
DELIMITER //
CREATE PROCEDURE sp_log_navigation_trip(
  IN p_user_id BIGINT,
  IN p_from_node VARCHAR(120),
  IN p_to_node VARCHAR(120),
  IN p_mode VARCHAR(80),
  IN p_distance INT,
  IN p_time VARCHAR(40),
  IN p_status VARCHAR(80)
)
BEGIN
  INSERT INTO navigation_history (user_id, from_node, to_node, travel_mode, distance_meters, estimated_time, journey_date, status)
  VALUES (p_user_id, p_from_node, p_to_node, p_mode, p_distance, p_time, 'Just now', p_status);
END //
DELIMITER ;
