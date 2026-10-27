package tech.ruslo.starter.client.server;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tech.ruslo.server.dto.member.MemberClient;

@Service
public class MemberClientImpl implements MemberClient {
    private static final String MEMBERS_PATH = "/servers/{serverId}/members/{userId}";
    private final RestClient restClient;

    public MemberClientImpl(RestClient serverRestClient) {
        this.restClient = serverRestClient;
    }

    @Override
    public void delete(long userId, long serverId) {
        restClient.delete()
                .uri(MEMBERS_PATH, serverId, userId)
                .retrieve()
                .toBodilessEntity();
    }
}