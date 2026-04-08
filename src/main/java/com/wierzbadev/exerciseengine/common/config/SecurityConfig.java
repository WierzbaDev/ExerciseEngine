package com.wierzbadev.exerciseengine.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.expression.WebExpressionAuthorizationManager;

@Configuration
@EnableWebSecurity
@Profile("!test && !dev")
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, JwtAuthenticationConverter converter) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                                .requestMatchers("/actuator/*")
                                .access(new WebExpressionAuthorizationManager("hasIpAddress('10.0.0.5')"))

                                .requestMatchers("/api/v1/apple/**").permitAll()
                                .requestMatchers(
                                        "/api/v1/terms/create",
                                        "/api/v1/plan-templates",
                                        "/api/v1/exercise-definitions"
                                ).hasRole("ADMIN")
                                .requestMatchers("/api/**").authenticated()
                        )
                .oauth2ResourceServer(oauth2 -> oauth2
                        .jwt(jwt -> jwt
                                .jwtAuthenticationConverter(converter)
                        )
                );

        return http.build();
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring()
                .requestMatchers("/api/v1/apple/**");
    }
}
