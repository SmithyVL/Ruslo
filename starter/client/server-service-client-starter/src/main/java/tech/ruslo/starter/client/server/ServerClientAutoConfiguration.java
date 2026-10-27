package tech.ruslo.starter.client.server;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.client.RestClient;
import tech.ruslo.yml.expander.YmlPropertySourceFactory;

@AutoConfiguration
@ComponentScan
@PropertySource(value = "classpath:server-client.yml", factory = YmlPropertySourceFactory.class)
public class ServerClientAutoConfiguration {
    @Value("${ruslo.server-service.client.url}")
    private String serverServiceUrl;

    @Bean
    public RestClient serverRestClient() {
        return RestClient.create(serverServiceUrl);
    }
}
