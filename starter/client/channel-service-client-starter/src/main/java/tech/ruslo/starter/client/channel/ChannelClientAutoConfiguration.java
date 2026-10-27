package tech.ruslo.starter.client.channel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.web.client.RestClient;
import tech.ruslo.yml.expander.YmlPropertySourceFactory;

@AutoConfiguration
@ComponentScan
@PropertySource(value = "classpath:channel-client.yml", factory = YmlPropertySourceFactory.class)
public class ChannelClientAutoConfiguration {
    @Value("${ruslo.channel-service.client.url}")
    private String channelServiceUrl;

    @Bean
    public RestClient channelRestClient() {
        return RestClient.create(channelServiceUrl);
    }
}
