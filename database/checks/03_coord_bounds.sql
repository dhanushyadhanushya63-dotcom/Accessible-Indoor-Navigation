USE accessible_navigation;

SELECT id, coord_x, coord_y FROM graph_nodes
WHERE coord_x < 0 OR coord_x > 1020 OR coord_y < 0 OR coord_y > 680;
