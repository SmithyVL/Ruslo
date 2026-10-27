package tech.ruslo.gateway.security.access;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tech.ruslo.starter.security.service.TokenService;

@Service
@RequiredArgsConstructor
public class AccessService {
    private static final String INCORRECT_PASSWORD = "Incorrect password";

    private final TokenService tokenService;
    private final PasswordEncoder encoder;

    public void checkPassword(String checkPassword, String password) {
        if (!encoder.matches(checkPassword, password)) {
            throw new org.springframework.security.access.AccessDeniedException(INCORRECT_PASSWORD);
        }
    }

    public String encodePassword(String password) {
        return encoder.encode(password);
    }

    public String generateToken(String username, Long userId) {
        return tokenService.generateToken(username, userId);
    }
}