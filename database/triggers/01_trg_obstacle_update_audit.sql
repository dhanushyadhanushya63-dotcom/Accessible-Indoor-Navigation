USE accessible_navigation;

DROP TRIGGER IF EXISTS trg_obstacle_update_audit;
DELIMITER //
CREATE TRIGGER trg_obstacle_update_audit
AFTER UPDATE ON obstacles
FOR EACH ROW
BEGIN
  IF OLD.blocked <> NEW.blocked THEN
    INSERT INTO accessibility_audit_logs (entity_name, entity_id, action_type, notes)
    VALUES ('obstacles', NEW.id, IF(NEW.blocked, 'AUTO_BLOCK_LOG', 'AUTO_CLEAR_LOG'), CONCAT('Location: ', NEW.location));
  END IF;
END //
DELIMITER ;
