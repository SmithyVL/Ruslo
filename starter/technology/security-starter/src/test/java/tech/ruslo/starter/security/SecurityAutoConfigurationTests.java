package tech.ruslo.starter.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import tech.ruslo.starter.security.config.properties.SecurityProperties;
import tech.ruslo.starter.security.properties.JwtProperties;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = SecurityAutoConfiguration.class)
class SecurityAutoConfigurationTests {
    @Autowired
    private JwtProperties jwtProperties;

    @Autowired
    private SecurityProperties securityProperties;

    @Test
    void contextLoads() {
        assertThat(jwtProperties.issuer()).isNotBlank();
        assertThat(jwtProperties.key()).isNotBlank();
        assertThat(jwtProperties.expiration()).isNotNull();
        assertThat(securityProperties.permitAllPaths()).isNotEmpty();
    }
}