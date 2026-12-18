USE accessible_navigation;

SELECT 'users' AS tbl, COUNT(*) AS cnt FROM users
UNION ALL SELECT 'graph_nodes', COUNT(*) FROM graph_nodes
UNION ALL SELECT 'graph_edges', COUNT(*) FROM graph_edges
UNION ALL SELECT 'obstacles', COUNT(*) FROM obstacles
UNION ALL SELECT 'node_translations', COUNT(*) FROM node_translations;
