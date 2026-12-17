package com.naviable.controller;

import com.naviable.dto.DashboardSummaryDto;
import com.naviable.repository.GraphNodeRepository;
import com.naviable.repository.NavigationHistoryRepository;
import com.naviable.repository.ObstacleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ObstacleRepository obstacleRepository;
    private final GraphNodeRepository nodeRepository;
    private final NavigationHistoryRepository historyRepository;

    public DashboardController(ObstacleRepository obstacleRepository,
                               GraphNodeRepository nodeRepository,
                               NavigationHistoryRepository historyRepository) {
        this.obstacleRepository = obstacleRepository;
        this.nodeRepository = nodeRepository;
        this.historyRepository = historyRepository;
    }

    @GetMapping("/summary")
    public ResponseEntity<DashboardSummaryDto> getSummary() {
        long activeObstacles = obstacleRepository.countByBlockedTrue();
        long mappedNodes = nodeRepository.count();
        long totalTrips = historyRepository.count();

        return ResponseEntity.ok(new DashboardSummaryDto(
                12,
                384,
                99.4,
                activeObstacles,
                mappedNodes,
                totalTrips
        ));
    }
}
