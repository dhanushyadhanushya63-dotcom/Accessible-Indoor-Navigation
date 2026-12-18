USE accessible_navigation;

ALTER TABLE graph_edges
  ADD CONSTRAINT chk_positive_distance CHECK (distance_meters > 0);

ALTER TABLE users
  ADD CONSTRAINT chk_slope_tolerance CHECK (slope_tolerance BETWEEN 1 AND 3);
