USE accessible_navigation;

INSERT INTO navigation_history (user_id, from_node, to_node, travel_mode, distance_meters, estimated_time, journey_date, status)
SELECT u.id, 'Main Entrance', 'Seminar Hall', 'Wheelchair (Stair-Free)', 115, '2.5 min', 'Today, 10:15 AM', 'Rerouted (Obstacle Avoided)'
FROM users u WHERE u.email = 'dhanushya.muthumani@campus.edu'
AND NOT EXISTS (SELECT 1 FROM navigation_history LIMIT 1);

INSERT INTO navigation_history (user_id, from_node, to_node, travel_mode, distance_meters, estimated_time, journey_date, status)
SELECT u.id, 'Room 101', 'Library', 'Stair-Free / Elevator', 85, '1.8 min', 'Yesterday, 3:40 PM', 'Completed'
FROM users u WHERE u.email = 'dhanushya.muthumani@campus.edu'
AND (SELECT COUNT(*) FROM navigation_history) = 1;
