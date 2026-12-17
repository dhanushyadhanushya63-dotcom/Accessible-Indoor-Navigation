package com.naviable.service;

import com.naviable.model.Obstacle;
import com.naviable.repository.ObstacleRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

/**
 * Manages real-time corridor obstacle records and block/unblock state toggles.
 */
@Service
public class ObstacleService {

    private final ObstacleRepository obstacleRepository;

    public ObstacleService(ObstacleRepository obstacleRepository) {
        this.obstacleRepository = obstacleRepository;
    }

    public List<Obstacle> getAllObstacles() {
        return obstacleRepository.findAll();
    }

    public Obstacle createObstacle(Obstacle obstacle) {
        if (obstacle.getId() == null || obstacle.getId().isBlank()) {
            obstacle.setId("obs-" + System.currentTimeMillis());
        }
        if (obstacle.getReportedAt() == null || obstacle.getReportedAt().isBlank()) {
            obstacle.setReportedAt("Just now");
        }
        obstacle.setUpdatedAt(Instant.now());
        return obstacleRepository.save(obstacle);
    }

    public Obstacle toggleBlocked(String id, boolean blocked) {
        Obstacle obstacle = obstacleRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Obstacle not found: " + id));
        obstacle.setBlocked(blocked);
        obstacle.setUpdatedAt(Instant.now());
        return obstacleRepository.save(obstacle);
    }

    public void deleteObstacle(String id) {
        if (!obstacleRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Obstacle not found: " + id);
        }
        obstacleRepository.deleteById(id);
    }
}
