package com.seungwonnavi;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class KakaoRouteProvider implements RouteProvider {

    private final RestClient kakaoRestClient;

    @Override
    public RouteInfo findRoute(Location start, Location end) {
        URI uri = UriComponentsBuilder.fromPath("/v1/directions")
                .queryParam("origin", start.toCommaString())
                .queryParam("destination", end.toCommaString())
                .queryParam("priority", "RECOMMEND")
                .build()
                .toUri();

        log.info("Kakao Navigation API Call: {}", uri);
        KakaoDirectionsResponse response = kakaoRestClient.get()
                .uri(uri)
                .retrieve()
                .body(KakaoDirectionsResponse.class);

        if (response == null || response.routes().isEmpty()) {
            throw new RuntimeException("경로를 찾을 수 없습니다.");
        }

        var route = response.routes().get(0);
        var summary = route.summary();

        List<Location> path = new ArrayList<>();

        for (var section : route.sections()) {
            for (var road : section.roads()) {
                List<Double> vertexes = road.vertexes();
                for (int i = 0; i < vertexes.size(); i += 2) {
                    double lng = vertexes.get(i);
                    double lat = vertexes.get(i + 1);
                    path.add(new Location(lat, lng));
                }
            }
        }

        return new RouteInfo(summary.distance(), summary.duration(), path);
    }

    record KakaoDirectionsResponse(List<Route> routes) {
        record Route(Summary summary, List<Section> sections) {}
        record Summary(int distance, int duration) {}

        record Section(List<Road> roads) {}
        record Road(List<Double> vertexes) {}
    }
}