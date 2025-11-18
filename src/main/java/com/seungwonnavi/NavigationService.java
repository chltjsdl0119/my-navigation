package com.seungwonnavi;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NavigationService {

    private final RouteProvider routeProvider;

    public RouteInfo calculateRoute(double startLat, double startLng, double endLat, double endLng) {
        Location start = new Location(startLat, startLng);
        Location end = new Location(endLat, endLng);

        return routeProvider.findRoute(start, end);
    }
}