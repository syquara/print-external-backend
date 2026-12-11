package com.print.external.security;

import java.io.IOException;
import java.time.Duration;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.print.external.config.RateLimitConfig;
import com.print.external.i18n.MessageResolver;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoginRateLimitFilter extends AbstractRateLimitFilter {

    private final RateLimitConfig config;
    private final MessageResolver messageResolver;

    public LoginRateLimitFilter(RateLimitService service, ObjectMapper objectMapper, RateLimitConfig config, MessageResolver messageResolver) {
        super(service, objectMapper);
        this.config = config;
        this.messageResolver = messageResolver;
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {

       return !request.getRequestURI().equals("/auth/login");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String ip = request.getRemoteAddr();

        boolean permitido = consumirPermissao( "LOGIN_" + ip, config.getLogin().getCapacity(), Duration.ofMinutes(config.getLogin().getDuration()));

        if (!permitido) {
            responderLimiteExcedido(response, messageResolver.getMessage("error.rate.login.limit.exceeded"));
            return;
        }

        filterChain.doFilter(request, response);
    }
}
