USE accessible_navigation;

INSERT INTO graph_edges (from_node_id, to_node_id, distance_meters, accessible, has_stairs, corridor_id)
SELECT * FROM (
  SELECT 'main-entrance', 'reception', 15, TRUE, FALSE, NULL UNION ALL
  SELECT 'main-entrance', 'restroom', 18, TRUE, FALSE, NULL UNION ALL
  SELECT 'main-entrance', 'terrace-ramp', 55, TRUE, FALSE, NULL UNION ALL
  SELECT 'terrace-ramp', 'seminar-hall', 60, TRUE, FALSE, NULL UNION ALL
  SELECT 'reception', 'elevator', 14, TRUE, FALSE, NULL UNION ALL
  SELECT 'reception', 'corridor-a-center', 18, TRUE, FALSE, NULL UNION ALL
  SELECT 'elevator', 'corridor-a-west', 18, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-a-west', 'corridor-a-center', 28, TRUE, FALSE, 'corridor-a' UNION ALL
  SELECT 'corridor-a-center', 'corridor-a-east', 22, TRUE, FALSE, 'corridor-a' UNION ALL
  SELECT 'corridor-a-west', 'room-101', 15, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-a-center', 'room-102', 15, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-a-center', 'room-103', 16, TRUE, FALSE, NULL UNION ALL
  SELECT 'room-103', 'comp-lab', 15, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-a-center', 'restroom', 18, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-a-center', 'staircase', 12, FALSE, TRUE, NULL UNION ALL
  SELECT 'staircase', 'corridor-b-north', 14, FALSE, TRUE, NULL UNION ALL
  SELECT 'corridor-a-east', 'corridor-b-north', 18, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-a-east', 'corridor-b-south', 16, TRUE, FALSE, 'corridor-b' UNION ALL
  SELECT 'corridor-b-north', 'comp-lab', 12, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-b-north', 'library', 16, TRUE, FALSE, NULL UNION ALL
  SELECT 'corridor-b-south', 'seminar-hall', 14, TRUE, FALSE, NULL
) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM graph_edges LIMIT 1);
