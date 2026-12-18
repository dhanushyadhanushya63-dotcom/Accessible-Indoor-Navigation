USE accessible_navigation;

INSERT IGNORE INTO buildings (code, name, total_floors, ada_certified)
VALUES
  ('BLDG-1', 'Main Academic Complex - Building 1', 3, TRUE),
  ('BLDG-2', 'Science & Robotics Complex - Building 2', 4, TRUE),
  ('BLDG-3', 'Health & Student Wellness Center - Building 3', 2, TRUE);

INSERT INTO floors (building_id, floor_level, label, elevator_available)
SELECT b.id, 0, 'Ground Floor (L0)', TRUE FROM buildings b WHERE b.code = 'BLDG-1'
AND NOT EXISTS (SELECT 1 FROM floors LIMIT 1);
