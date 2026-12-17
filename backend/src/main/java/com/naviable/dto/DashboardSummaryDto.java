package com.naviable.dto;

public record DashboardSummaryDto(
    int totalBuildings,
    int totalRoomsAndLabs,
    double accessibleRouteCoverage,
    long activeObstaclesCount,
    long totalMappedNodes,
    long totalHistoryTrips
) {}
