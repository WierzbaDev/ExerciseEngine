package com.wierzbadev.exerciseengine.common.config;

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

@Component
@RequiredArgsConstructor
@Slf4j
public class UserProvisionFilter extends OncePerRequestFilter {

    private final CurrentUserProvider currentUserProvider;
    private final EnsureUserExistsService ensureUserExistsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            long startTime = System.currentTimeMillis();
            CurrentIdentity identity = currentUserProvider.getCurrentIdentity();
            ensureUserExistsService.ensure(identity);
            log.info("CurrentIdentity took: {}", System.currentTimeMillis() - startTime);

        } catch (IllegalStateException e) {
        }
        filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return request.getRequestURI().startsWith("/api/v1/user/delete");
    }
}
