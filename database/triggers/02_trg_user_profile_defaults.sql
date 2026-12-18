USE accessible_navigation;

DROP TRIGGER IF EXISTS trg_user_profile_defaults;
DELIMITER //
CREATE TRIGGER trg_user_profile_defaults
BEFORE INSERT ON users
FOR EACH ROW
BEGIN
  IF NEW.mobility_profile = 'VISUAL' THEN
    SET NEW.voice_guidance = TRUE;
  ELSEIF NEW.mobility_profile = 'WHEELCHAIR' THEN
    SET NEW.wheelchair_mode = TRUE;
    SET NEW.avoid_stairs = TRUE;
  END IF;
END //
DELIMITER ;
