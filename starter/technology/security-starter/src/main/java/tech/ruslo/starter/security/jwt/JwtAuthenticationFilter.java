package tech.ruslo.starter.security.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.filter.OncePerRequestFilter;
import tech.ruslo.starter.security.config.properties.SecurityProperties;
import tech.ruslo.starter.security.service.TokenService;

import java.io.IOException;
import java.util.List;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private static final String BEARER_PREFIX = "Bearer ";
    private static final String ROLE_USER = "ROLE_USER";
    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    private final TokenService tokenService;
    private final SecurityProperties securityProperties;

    public JwtAuthenticationFilter(TokenService tokenService, SecurityProperties securityProperties) {
        this.tokenService = tokenService;
        this.securityProperties = securityProperties;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        var uri = request.getRequestURI();
        return securityProperties.permitAllPaths().stream()
                .anyMatch(pattern -> PATH_MATCHER.match(pattern, uri));
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        var header = request.getHeader(AUTHORIZATION);
        if (header == null || !header.startsWith(BEARER_PREFIX)) {
            response.setStatus(UNAUTHORIZED.value());
            return;
        }

        var token = header.substring(BEARER_PREFIX.length());
        if (!tokenService.isValidToken(token)) {
            response.setStatus(UNAUTHORIZED.value());
            return;
        }

        var authentication = new UsernamePasswordAuthenticationToken(
                tokenService.extractUsername(token),
                token,
                List.of(new SimpleGrantedAuthority(ROLE_USER))
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        filterChain.doFilter(request, response);
    }
}