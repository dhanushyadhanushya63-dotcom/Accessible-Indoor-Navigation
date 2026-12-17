package com.naviable.controller;

import com.naviable.dto.RouteRequest;
import com.naviable.dto.RouteResponse;
import com.naviable.model.GraphNode;
import com.naviable.service.DijkstraRoutingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    private final DijkstraRoutingService routingService;

    public RouteController(DijkstraRoutingService routingService) {
        this.routingService = routingService;
    }

    @GetMapping("/nodes")
    public ResponseEntity<List<GraphNode>> getGraphNodes() {
        return ResponseEntity.ok(routingService.getAllNodes());
    }

    @PostMapping("/calculate")
    public ResponseEntity<RouteResponse> calculateRoute(@Valid @RequestBody RouteRequest request) {
        RouteResponse response = routingService.findShortestRoute(request);
        if (response == null) {
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_ENTITY,
                    "No accessible route available between selected nodes.");
        }
        return ResponseEntity.ok(response);
    }
}
