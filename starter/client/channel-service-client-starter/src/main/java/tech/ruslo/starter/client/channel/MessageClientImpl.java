package tech.ruslo.starter.client.channel;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tech.ruslo.channel.dto.message.MessageClient;
import tech.ruslo.channel.dto.message.MessageDto;
import tech.ruslo.channel.dto.message.MessagesFindParams;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
public class MessageClientImpl implements MessageClient {
    private static final String MESSAGES_PATH = "/messages";
    private static final String CHANNEL_ID_PARAM = "channelId";
    private static final String LIMIT_PARAM = "limit";
    private static final String AROUND_PARAM = "around";
    private static final String BEFORE_PARAM = "before";
    private static final String AFTER_PARAM = "after";

    private final RestClient restClient;

    public MessageClientImpl(RestClient channelRestClient) {
        this.restClient = channelRestClient;
    }

    @Override
    public MessageDto save(MessageDto message) {
        return restClient.post()
                .uri(MESSAGES_PATH)
                .contentType(APPLICATION_JSON)
                .body(message)
                .retrieve()
                .body(MessageDto.class);
    }

    @Override
    public List<MessageDto> find(MessagesFindParams params) {
        return restClient.get()
                .uri(uri -> {
                    var builder = uri.path(MESSAGES_PATH)
                            .queryParam(CHANNEL_ID_PARAM, params.channelId())
                            .queryParam(LIMIT_PARAM, params.limit());
                    if (params.around() != null) {
                        builder = builder.queryParam(AROUND_PARAM, params.around());
                    }
                    if (params.before() != null) {
                        builder = builder.queryParam(BEFORE_PARAM, params.before());
                    }
                    if (params.after() != null) {
                        builder = builder.queryParam(AFTER_PARAM, params.after());
                    }
                    return builder.build();
                })
                .retrieve()
                .body(new ParameterizedTypeReference<List<MessageDto>>() {
                });
    }

    @Override
    public void delete(long id) {
        restClient.delete()
                .uri(MESSAGES_PATH + "/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}