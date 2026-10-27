package tech.ruslo.starter.security.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import tech.ruslo.starter.security.properties.JwtProperties;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

import static java.util.Date.from;

@Service
public class TokenService {
    private static final String CLAIM_USER_ID = "userId";
    private final JwtProperties jwtProperties;
    private final SecretKey signingKey;

    public TokenService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
        this.signingKey = Keys.hmacShaKeyFor(jwtProperties.key().getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String username, Long userId) {
        return Jwts.builder()
                .claims()
                .issuer(jwtProperties.issuer())
                .subject(username)
                .issuedAt(from(Instant.now()))
                .add(Map.of(CLAIM_USER_ID, userId))
                .and()
                .expiration(Date.from(Instant.now().plus(jwtProperties.expiration())))
                .signWith(signingKey)
                .compact();
    }

    public boolean isValid(String token, String username) {
        return Objects.equals(extractUsername(token), username);
    }

    public boolean isValidToken(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public long extractUserId(String token) {
        return extractAllClaims(token).get(CLAIM_USER_ID, Long.class);
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(signingKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}