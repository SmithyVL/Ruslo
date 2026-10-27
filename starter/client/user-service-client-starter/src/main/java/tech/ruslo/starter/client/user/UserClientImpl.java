package tech.ruslo.starter.client.user;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tech.ruslo.user.dto.UserClient;
import tech.ruslo.user.dto.UserDto;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Service
public class UserClientImpl implements UserClient {
    private static final String USERS_PATH = "/users";
    private final RestClient restClient;

    public UserClientImpl(RestClient userRestClient) {
        this.restClient = userRestClient;
    }

    @Override
    public UserDto save(UserDto user) {
        return restClient.post()
                .uri(USERS_PATH)
                .contentType(APPLICATION_JSON)
                .body(user)
                .retrieve()
                .body(UserDto.class);
    }

    @Override
    public UserDto find(String username) {
        return restClient.get()
                .uri(uri -> uri.path(USERS_PATH).queryParam("username", username).build())
                .retrieve()
                .body(UserDto.class);
    }
}