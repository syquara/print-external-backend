package com.print.external.security;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.filter.OncePerRequestFilter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.print.external.dto.response.ErrorDTO;

import io.github.bucket4j.Bucket;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class AbstractRateLimitFilter extends OncePerRequestFilter {

    private final RateLimitService rateLimitService;
    private final ObjectMapper objectMapper;

    protected boolean consumirPermissao(String key, long capacity, Duration duration) {

        Bucket bucket = rateLimitService.resolveBucket(key, capacity, duration);

        return bucket.tryConsume(1);
    }

    protected void responderLimiteExcedido(HttpServletResponse response, String message) throws IOException {

        response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        ErrorDTO error = ErrorDTO.builder()
                .success(false)
                .message(message)
                .exception(null)
                .build();

        response.getWriter().write(objectMapper.writeValueAsString(error));
    }
}