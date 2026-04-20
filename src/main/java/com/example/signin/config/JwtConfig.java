package com.example.signin.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app.jwt")
public class JwtConfig {
    private String secret = "your-256-bit-secret-key-here-minimum-32-chars";
    private long expiration = 86400000; // 24 hours
}
