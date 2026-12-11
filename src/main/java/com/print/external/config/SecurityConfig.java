package com.print.external.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.print.external.security.JwtAuthenticationFilter;
import com.print.external.security.LoginRateLimitFilter;
import com.print.external.security.PrintRateLimitFilter;
import com.print.external.security.SecurityEndpoints;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

	private static final String ROLE_ADMIN = "ROLE_ADMIN";
	
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final LoginRateLimitFilter loginRateLimitFilter;
    private final PrintRateLimitFilter printRateLimitFilter;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

            .authorizeHttpRequests(auth -> auth

                    // Public endpoints
                    .requestMatchers(SecurityEndpoints.PUBLIC)
                    .permitAll()

                    // Only administrators can print.
                    .requestMatchers(SecurityEndpoints.ROLE_ADMIN)
                    .hasAuthority(ROLE_ADMIN)

                    // Any other endpoint requires authentication.
                    .anyRequest()
                    .authenticated())
        
            // Maintain the sequence
            .addFilterBefore(loginRateLimitFilter, UsernamePasswordAuthenticationFilter.class)
            
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)

	        .addFilterAfter(printRateLimitFilter, JwtAuthenticationFilter.class);
        
        return http.build();
    }
    
}
