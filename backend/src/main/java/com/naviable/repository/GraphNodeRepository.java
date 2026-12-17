package com.naviable.repository;

import com.naviable.model.GraphNode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GraphNodeRepository extends JpaRepository<GraphNode, String> {
    List<GraphNode> findByFloorLevel(int floorLevel);
}
