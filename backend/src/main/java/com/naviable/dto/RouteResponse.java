package com.naviable.dto;

import java.util.List;

public record RouteResponse(
    List<String> path,
    int distance,
    String travelTime,
    List<RouteStepDto> instructions,
    boolean accessible,
    boolean corridorBAvoided
) {}
