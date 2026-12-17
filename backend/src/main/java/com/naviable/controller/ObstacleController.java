package com.naviable.controller;

import com.naviable.model.Obstacle;
import com.naviable.service.ObstacleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/obstacles")
public class ObstacleController {

    private final ObstacleService obstacleService;

    public ObstacleController(ObstacleService obstacleService) {
        this.obstacleService = obstacleService;
    }

    @GetMapping
    public ResponseEntity<List<Obstacle>> listObstacles() {
        return ResponseEntity.ok(obstacleService.getAllObstacles());
    }

    @PostMapping
    public ResponseEntity<Obstacle> createObstacle(@RequestBody Obstacle obstacle) {
        return ResponseEntity.ok(obstacleService.createObstacle(obstacle));
    }

    @PatchMapping("/{id}/toggle")
    public ResponseEntity<Obstacle> toggleObstacle(@PathVariable String id,
                                                   @RequestBody Map<String, Boolean> body) {
        boolean blocked = body.getOrDefault("blocked", true);
        return ResponseEntity.ok(obstacleService.toggleBlocked(id, blocked));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteObstacle(@PathVariable String id) {
        obstacleService.deleteObstacle(id);
        return ResponseEntity.noContent().build();
    }
}
