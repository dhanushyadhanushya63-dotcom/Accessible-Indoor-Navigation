USE accessible_navigation;

INSERT IGNORE INTO graph_nodes (id, name, short_name, category, coord_x, coord_y, door_x, door_y, floor_level, accessible, has_stairs, corridor_id, description)
VALUES
  ('corridor-a-west', 'Corridor A (West Junction)', 'Corridor A (West)', 'Hallway', 230, 330, NULL, NULL, 0, TRUE, FALSE, 'corridor-a', NULL),
  ('corridor-a-center', 'Corridor A (Central Atrium)', 'Corridor A (Center)', 'Hallway', 500, 330, NULL, NULL, 0, TRUE, FALSE, 'corridor-a', NULL),
  ('corridor-a-east', 'Corridor A (East Junction)', 'Corridor A (East)', 'Hallway', 740, 330, NULL, NULL, 0, TRUE, FALSE, 'corridor-a', NULL),
  ('corridor-b-north', 'Corridor B (North Hallway)', 'Corridor B (North)', 'Hallway', 740, 190, NULL, NULL, 0, TRUE, FALSE, 'corridor-b', NULL),
  ('corridor-b-south', 'Corridor B (South Hallway)', 'Corridor B (South)', 'Hallway', 740, 470, NULL, NULL, 0, TRUE, FALSE, 'corridor-b', NULL);
