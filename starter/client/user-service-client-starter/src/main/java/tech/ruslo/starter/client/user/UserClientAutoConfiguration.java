package tech.ruslo.starter.client.user;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.client.RestClient;
import tech.ruslo.yml.expander.YmlPropertySourceFactory;

@AutoConfiguration
@ComponentScan
@PropertySource(value = "classpath:user-client.yml", factory = YmlPropertySourceFactory.class)
public class UserClientAutoConfiguration {
    @Value("${ruslo.user-service.client.url}")
    private String userServiceUrl;

    @Bean
    public RestClient userRestClient() {
        return RestClient.create(userServiceUrl);
    }
}