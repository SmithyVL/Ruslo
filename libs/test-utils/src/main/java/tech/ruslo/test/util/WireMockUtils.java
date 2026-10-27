package tech.ruslo.test.util;

import com.github.tomakehurst.wiremock.client.MappingBuilder;

import static com.github.tomakehurst.wiremock.client.WireMock.aResponse;
import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.HttpStatus.OK;

public final class WireMockUtils {

    private WireMockUtils() {
    }

    public static MappingBuilder success(MappingBuilder mapping, String body) {
        return mapping.willReturn(aResponse()
                .withStatus(OK.value())
                .withHeader(CONTENT_TYPE, "application/json")
                .withBody(body));
    }
}
