package com.seungwonnavi;

public interface RouteProvider {
    RouteInfo findRoute(Location start, Location end);
}
