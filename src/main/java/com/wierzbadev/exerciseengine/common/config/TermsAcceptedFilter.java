package com.wierzbadev.exerciseengine.common.config;

import com.wierzbadev.exerciseengine.terms.application.TermsPolicy;
import com.wierzbadev.exerciseengine.terms.domain.exception.TermsNotFoundException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Slf4j
@Profile("!test")
@Component
@RequiredArgsConstructor
public class TermsAcceptedFilter extends OncePerRequestFilter {

    private final TermsPolicy termsPolicy;

    private static final List<String> EXCLUDED_PATHS = List.of(
            "/api/v1/terms/confirm",
            "/api/v1/terms/latest",
            "/api/v1/apple/notifications"
    );

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       String path = request.getRequestURI();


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

           boolean isAdmin = jwtAuth.getAuthorities().stream()
                   .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

           if (isAdmin) {
               filterChain.doFilter(request, response);
               return;
           }

           try {
               long startTime = System.currentTimeMillis();
               String subject = jwtAuth.getToken().getSubject();
               boolean accepted = termsPolicy.hasAccepted(subject);
               log.info("Terms took {}", System.currentTimeMillis() - startTime);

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
           } catch (TermsNotFoundException ex) {
               response.setStatus(HttpServletResponse.SC_NOT_FOUND);
               response.setContentType("application/json");
               response.getWriter().write("""
            { "error": "TERMS_NOT_FOUND" }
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
