USE accessible_navigation;

-- Ensure no self-looping edges exist in graph_edges
ALTER TABLE graph_edges
  ADD CONSTRAINT chk_no_self_loop CHECK (from_node_id <> to_node_id);
