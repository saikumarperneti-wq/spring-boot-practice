package com.codingshuttle.spring_boot_practice.excercises.module5.filters;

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
public class LoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("======== Incoming Request ======= ");
        log.info("Method: {}", request.getMethod());
        log.info("URI: {}" ,request.getRequestURI());
        log.info("Content Type: {}", request.getContentType());

        try {
            filterChain.doFilter(request, response);
        } finally {
            log.info("======== Outgoing Response ======= ");
            log.info("Status: {}", response.getStatus());
            log.info("Content Type: {}", response.getContentType());
        }
    }
}
