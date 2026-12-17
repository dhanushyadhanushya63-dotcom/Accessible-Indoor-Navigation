package com.naviable.repository;

import com.naviable.model.Obstacle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ObstacleRepository extends JpaRepository<Obstacle, String> {
    List<Obstacle> findByBlockedTrue();
    long countByBlockedTrue();
}
