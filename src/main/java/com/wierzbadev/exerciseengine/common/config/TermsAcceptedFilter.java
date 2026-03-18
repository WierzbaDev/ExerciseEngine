package com.wierzbadev.exerciseengine.common.config;

import com.wierzbadev.exerciseengine.terms.application.TermsPolicy;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Profile("!test && !dev")
@Component
@RequiredArgsConstructor
public class TermsAcceptedFilter extends OncePerRequestFilter {

    private final TermsPolicy termsPolicy;

    private static final List<String> EXCLUDED_PATHS = List.of(
            "/api/terms/accept",
            "/api/terms/latest"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       String path = request.getRequestURI();

        System.out.println(path);

       if (EXCLUDED_PATHS.stream().anyMatch(path::startsWith)) {
           filterChain.doFilter(request, response);
           return;
       }

        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

       if (authentication == null || !authentication.isAuthenticated() || authentication instanceof AnonymousAuthenticationToken) {
           filterChain.doFilter(request, response);
           return;
       }

       if (authentication instanceof JwtAuthenticationToken jwtAuth) {

           String subject = jwtAuth.getToken().getSubject();

           boolean accepted = termsPolicy.hasAccepted(subject);

           if (!accepted) {
               response.setStatus(HttpServletResponse.SC_FORBIDDEN);
               response.setContentType("application/json");

               response.getWriter().write("""
                       {
                         "error": "TERMS_NOT_ACCEPTED"
                       }
                       """);

               return;
           }
       }
       filterChain.doFilter(request, response);
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return request.getRequestURI().startsWith("/api/v1/user/delete");
    }
}
