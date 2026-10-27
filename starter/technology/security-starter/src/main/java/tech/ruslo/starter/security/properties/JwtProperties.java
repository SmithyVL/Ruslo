package tech.ruslo.starter.security.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties("jwt")
public record JwtProperties(String issuer, String key, Duration expiration) {
}