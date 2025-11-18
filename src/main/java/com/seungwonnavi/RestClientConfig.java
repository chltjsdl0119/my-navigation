package com.seungwonnavi;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

    private final KakaoProperties kakaoProperties;

    @Bean
    public RestClient kakaoRestClient(RestClient.Builder builder) {
        return builder
                .baseUrl(kakaoProperties.baseUrl())
                .defaultHeader("Authorization", "KakaoAK " + kakaoProperties.key())
                .defaultHeader("Content-Type", "application/json")
                .build();
    }
}
