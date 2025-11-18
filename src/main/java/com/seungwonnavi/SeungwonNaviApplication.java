package com.seungwonnavi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(KakaoProperties.class)
public class SeungwonNaviApplication {

    public static void main(String[] args) {
        SpringApplication.run(SeungwonNaviApplication.class, args);
    }

}
