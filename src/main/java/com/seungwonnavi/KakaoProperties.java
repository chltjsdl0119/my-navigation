package com.seungwonnavi;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "kakao.api")
public record KakaoProperties(
        String key,
        String baseUrl
) {
}
