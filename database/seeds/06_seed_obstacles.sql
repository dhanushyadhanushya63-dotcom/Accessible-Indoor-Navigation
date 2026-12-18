USE accessible_navigation;

INSERT IGNORE INTO obstacles (id, location, corridor_id, obstacle_type, severity, blocked, reported_at, details)
VALUES
  ('obs-corridor-b', 'Corridor B (Central Link)', 'corridor-b', 'Floor Maintenance & Wet Surface', 'high', TRUE, '10 mins ago', 'Deep tile cleaning and buffing in progress. Slippery floor hazard.'),
  ('obs-staircase-north', 'North Stairwell', 'staircase', 'Handrail Repair', 'medium', FALSE, '2 hours ago', 'Scheduled mechanical handrail reinforcement.'),
  ('obs-west-ramp', 'West Wing Ramp Entrance', 'west-ramp', 'Temporary Equipment Unloading', 'low', FALSE, '35 mins ago', 'Audio-visual equipment delivery. Cleared for pedestrian traffic.');
