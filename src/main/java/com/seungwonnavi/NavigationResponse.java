package com.seungwonnavi;

import java.util.List;

public record NavigationResponse(
        int distanceMeter,
        int durationSeconds,
        String formattedTime,
        List<Location> path
) {
    public static NavigationResponse from(RouteInfo info) {
        return new NavigationResponse(
                info.totalDistanceMeter(),
                info.totalDurationSeconds(),
                formatSeconds(info.totalDurationSeconds()),
                info.path()
        );
    }

    private static String formatSeconds(int totalSeconds) {
        int min = totalSeconds / 60;
        int hour = min / 60;
        min = min % 60;
        return hour > 0 ? String.format("%d시간 %d분", hour, min) : String.format("%d분", min);
    }
}
