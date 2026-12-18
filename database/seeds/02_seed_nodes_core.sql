USE accessible_navigation;

INSERT IGNORE INTO graph_nodes (id, name, short_name, category, coord_x, coord_y, door_x, door_y, floor_level, accessible, has_stairs, corridor_id, description)
VALUES
  ('main-entrance', 'Main Campus Entrance', 'Entrance', 'Entrance / Exit', 500, 560, 500, 520, 0, TRUE, FALSE, NULL, 'Ground floor main access with automatic wide sliding doors and gentle tactile slope.'),
  ('reception', 'Reception & Visitor Center', 'Reception', 'Information & Admin', 370, 470, 400, 420, 0, TRUE, FALSE, NULL, 'Central help desk, braille building directory, and audio assistance kiosk.'),
  ('restroom', 'Unisex Accessible Restroom', 'Accessible Restroom', 'Restroom Facility', 630, 470, 610, 410, 0, TRUE, FALSE, NULL, 'Fully ADA-compliant with grab bars, emergency pull cord, and motion sensors.'),
  ('elevator', 'Elevator A (Central Atrium)', 'Elevator A', 'Vertical Transit', 250, 470, 250, 410, 0, TRUE, FALSE, NULL, 'High-speed elevator with voice floor announcements and low braille control buttons.'),
  ('staircase', 'Central Pedestrian Staircase', 'Staircase', 'Pedestrian Stairs', 630, 260, 630, 310, 0, FALSE, TRUE, NULL, 'Standard 18-step concrete flight connecting Ground Floor to Level 1.'),
  ('terrace-ramp', 'South Garden Terrace Ramp', 'Garden Ramp', 'Accessible Pathway', 740, 560, 740, 560, 0, TRUE, FALSE, NULL, 'Wide, smooth concrete ramp with 1:12 slope, non-slip texture, and dual handrails.');
