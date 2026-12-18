USE accessible_navigation;

DROP PROCEDURE IF EXISTS sp_toggle_obstacle;
DELIMITER //
CREATE PROCEDURE sp_toggle_obstacle(IN p_obstacle_id VARCHAR(64), IN p_blocked BOOLEAN)
BEGIN
  UPDATE obstacles
  SET blocked = p_blocked,
      reported_at = 'Just now'
  WHERE id = p_obstacle_id;

  INSERT INTO accessibility_audit_logs (entity_name, entity_id, action_type, notes)
  VALUES ('obstacles', p_obstacle_id, IF(p_blocked, 'BLOCKED', 'CLEARED'), 'Status toggled via sp_toggle_obstacle');
END //
DELIMITER ;
