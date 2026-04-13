package com.wierzbadev.exerciseengine.common.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.wierzbadev.exerciseengine.identity.application.EnsureUserExistsService;
import com.wierzbadev.exerciseengine.identity.domain.CurrentUserProvider;
import com.wierzbadev.exerciseengine.identity.domain.valueobject.CurrentIdentity;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserProvisionFilter extends OncePerRequestFilter {

    private final CurrentUserProvider currentUserProvider;
    private final EnsureUserExistsService ensureUserExistsService;

    private final Cache<String, Boolean> cache = Caffeine.newBuilder()
            .expireAfterWrite(Duration.ofMinutes(10))
            .maximumSize(10_000)
            .build();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            long startTime = System.currentTimeMillis();

            CurrentIdentity identity = currentUserProvider.getCurrentIdentity();
            String key = identity.keycloakId();

            Boolean cached = cache.getIfPresent(key);

            if (cached == null) {
                ensureUserExistsService.ensure(identity);
                cache.put(key, true);
            }

            log.info("CurrentIdentity took: {}", System.currentTimeMillis() - startTime);

        } catch (IllegalStateException e) {
        }
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String uri = request.getRequestURI();
        return uri.startsWith("/api/v1/user/delete")
                || uri.startsWith("/api/v1/apple/");

    }
}
