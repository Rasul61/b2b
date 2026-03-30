package com.example.demo.config;

import com.example.demo.entity.ApiKey;
import com.example.demo.repository.ApiKeyRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ApiKeyFilter extends OncePerRequestFilter {

    private final ApiKeyRepository apiKeyRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String requestKey = request.getHeader("X-API-KEY");

        if (requestKey == null || requestKey.isEmpty()) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            if (requestKey.length() > 8) {
                String prefix = requestKey.substring(0, 8);
                List<ApiKey> keys = apiKeyRepository.findAllByKeyPrefixAndActiveTrue(prefix);

                for (ApiKey apiKey : keys) {
                    if (passwordEncoder.matches(requestKey, apiKey.getHashedKey())) {
                        UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
                                apiKey.getCompany(),
                                null,
                                List.of(new SimpleGrantedAuthority("ROLE_API_USER"))
                        );
                        SecurityContextHolder.getContext().setAuthentication(auth);
                        break;
                    }
                }
            }
        } catch (Exception e) {
        }

        filterChain.doFilter(request, response);
    }
}