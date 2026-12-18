USE accessible_navigation;

INSERT IGNORE INTO graph_nodes (id, name, short_name, category, coord_x, coord_y, door_x, door_y, floor_level, accessible, has_stairs, corridor_id, description)
VALUES
  ('room-101', 'Room 101 - Lecture Theatre', 'Room 101', 'Academic Classroom', 220, 180, 230, 270, 0, TRUE, FALSE, NULL, 'Tiered seating with front-row level wheelchair bays, hearing loop installed.'),
  ('room-102', 'Room 102 - Smart Classroom', 'Room 102', 'Academic Classroom', 370, 180, 370, 270, 0, TRUE, FALSE, NULL, 'Interactive digital classroom with height-adjustable accessible desks.'),
  ('room-103', 'Room 103 - Seminar Room', 'Room 103', 'Academic Classroom', 520, 180, 520, 270, 0, TRUE, FALSE, NULL, 'Small group collaborative space with wide 36-inch clearance doorway.'),
  ('comp-lab', 'Advanced Computing Lab', 'Computer Lab', 'Laboratory', 670, 180, 710, 190, 0, TRUE, FALSE, NULL, 'High-performance computing workstations with assistive technology software.'),
  ('library', 'Central Digital Library', 'Library', 'Library & Resource Center', 880, 190, 800, 190, 0, TRUE, FALSE, NULL, 'Silent study zones, low-height checkout counters, and screen magnification stations.'),
  ('seminar-hall', 'Grand Seminar & Conference Hall', 'Seminar Hall', 'Auditorium & Events', 880, 470, 800, 470, 0, TRUE, FALSE, NULL, '250-seat multimedia hall with step-free stage ramp and companion seating.');
