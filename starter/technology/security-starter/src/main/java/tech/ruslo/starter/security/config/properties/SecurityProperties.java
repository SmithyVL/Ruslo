package tech.ruslo.starter.security.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties("security")
public record SecurityProperties(List<String> permitAllPaths) {
}