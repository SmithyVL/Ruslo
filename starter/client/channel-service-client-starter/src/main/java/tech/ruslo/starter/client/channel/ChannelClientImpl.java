package tech.ruslo.starter.client.channel;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tech.ruslo.channel.dto.ChannelClient;
import tech.ruslo.channel.dto.ChannelDto;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
public class ChannelClientImpl implements ChannelClient {
    private static final String CHANNELS_PATH = "/channels";
    private final RestClient restClient;

    public ChannelClientImpl(RestClient channelRestClient) {
        this.restClient = channelRestClient;
    }

    @Override
    public ChannelDto save(ChannelDto channel) {
        return restClient.post()
                .uri(CHANNELS_PATH)
                .contentType(APPLICATION_JSON)
                .body(channel)
                .retrieve()
                .body(ChannelDto.class);
    }

    @Override
    public List<ChannelDto> save(List<ChannelDto> channels) {
        return restClient.post()
                .uri(CHANNELS_PATH + "/batch")
                .contentType(APPLICATION_JSON)
                .body(channels)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ChannelDto>>() {
                });
    }

    @Override
    public void delete(Long id) {
        restClient.delete()
                .uri(CHANNELS_PATH + "/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}