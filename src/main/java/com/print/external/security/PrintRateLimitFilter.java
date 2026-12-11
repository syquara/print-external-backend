package com.print.external.security;

import java.io.IOException;
import java.time.Duration;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.print.external.config.RateLimitConfig;
import com.print.external.i18n.MessageResolver;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class PrintRateLimitFilter extends AbstractRateLimitFilter {

    private final RateLimitConfig config;
    private final MessageResolver messageResolver;

    public PrintRateLimitFilter(RateLimitService service, ObjectMapper objectMapper, RateLimitConfig config, MessageResolver messageResolver) {
        super(service, objectMapper);
        this.config = config;
        this.messageResolver = messageResolver;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

        return !request.getRequestURI().startsWith("/v1/print");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null || !authentication.isAuthenticated()) {
            filterChain.doFilter(request, response);
            return;
        }

        String username = authentication.getName();

        boolean permitido = consumirPermissao( "PRINT_" + username, config.getPrint().getCapacity(), Duration.ofMinutes(config.getPrint().getDuration()));

        if (!permitido) {
            responderLimiteExcedido(response, messageResolver.getMessage("error.rate.print.limit.exceeded"));
            return;
        }

        filterChain.doFilter(request, response);
    }
}