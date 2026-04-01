package com.wierzbadev.exerciseengine.common.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Component
@Profile("dev")
public class SimpleLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        ContentCachingRequestWrapper req =
                new ContentCachingRequestWrapper((HttpServletRequest) request);

        ContentCachingResponseWrapper res =
                new ContentCachingResponseWrapper((HttpServletResponse) response);

        long start = System.currentTimeMillis();

        try {
            chain.doFilter(req, res);
        } finally {
            long time = System.currentTimeMillis() - start;

            String requestBody = new String(req.getContentAsByteArray(), StandardCharsets.UTF_8);
            String responseBody = new String(res.getContentAsByteArray(), StandardCharsets.UTF_8);

            System.out.println("➡️ " + req.getMethod() + " " + req.getRequestURI());
            System.out.println("Request body: " + requestBody);
            System.out.println("⬅️ status: " + res.getStatus());
            System.out.println("Response body: " + responseBody);
            System.out.println("⏱ " + time + " ms");

            // 🔴 MEGA WAŻNE – bez tego response nie wróci do klienta!
            res.copyBodyToResponse();
        }
    }
}