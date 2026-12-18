USE accessible_navigation;

DROP PROCEDURE IF EXISTS sp_get_dashboard_kpis;
DELIMITER //
CREATE PROCEDURE sp_get_dashboard_kpis()
BEGIN
  SELECT
    (SELECT COUNT(*) FROM buildings) AS total_buildings,
    (SELECT COUNT(*) FROM graph_nodes) AS mapped_nodes,
    (SELECT COUNT(*) FROM obstacles WHERE blocked = TRUE) AS active_obstacles,
    (SELECT COUNT(*) FROM navigation_history) AS total_trips;
END //
DELIMITER ;
