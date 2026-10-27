package tech.ruslo.starter.client.server;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tech.ruslo.server.dto.ServerClient;
import tech.ruslo.server.dto.ServerDto;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
public class ServerClientImpl implements ServerClient {
    private static final String SERVERS_PATH = "/servers";
    private static final String USER_ID_PARAM = "userId";

    private final RestClient restClient;

    public ServerClientImpl(RestClient serverRestClient) {
        this.restClient = serverRestClient;
    }

    @Override
    public ServerDto save(ServerDto server) {
        return restClient.post()
                .uri(SERVERS_PATH)
                .contentType(APPLICATION_JSON)
                .body(server)
                .retrieve()
                .body(ServerDto.class);
    }

    @Override
    public List<ServerDto> findUserServers(long userId) {
        return restClient.get()
                .uri(uri -> uri.path(SERVERS_PATH).queryParam(USER_ID_PARAM, userId).build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<ServerDto>>() {
                });
    }
}