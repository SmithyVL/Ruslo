package tech.ruslo.starter.security;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import tech.ruslo.yml.expander.YmlPropertySourceFactory;

@AutoConfiguration
@ComponentScan
@PropertySource(value = "classpath:security.yml", factory = YmlPropertySourceFactory.class)
public class SecurityAutoConfiguration {
}
