package com.naviable.dto;

import jakarta.validation.constraints.NotBlank;

public record RouteRequest(
    @NotBlank String startNodeId,
    @NotBlank String endNodeId,
    boolean avoidStairs,
    boolean wheelchairMode,
    boolean avoidObstacles,
    boolean saveToHistory,
    Long userId
) {}
