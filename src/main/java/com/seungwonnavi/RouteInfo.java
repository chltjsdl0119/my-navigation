package com.seungwonnavi;

import java.util.List;

public record RouteInfo(
        int totalDistanceMeter,
        int totalDurationSeconds,
        List<Location> path
) {}
