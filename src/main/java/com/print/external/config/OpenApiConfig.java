package com.print.external.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.print.external.i18n.MessageResolver;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Configuration
public class OpenApiConfig {

    private static final String SECURITY_SCHEME_NAME = "bearerAuth";
    private static final String SECURITY_SCHEME = "bearer";
    private static final String SECURITY_BEARER_FORMAT = "JWT";
    
    private final MessageResolver messageResolver;
    
    
    @Bean
    OpenAPI customOpenAPI() {

        return new OpenAPI()

                .info(new Info()
                        .title(messageResolver.getMessage("open.api.info.title"))
                        .version(messageResolver.getMessage("open.api.info.version"))
                        .description(messageResolver.getMessage("open.api.info.description"))
                        .contact(new Contact()
                                .name(messageResolver.getMessage("open.api.info.contract.name"))
                                .email(messageResolver.getMessage("open.api.info.contract.email")))
                        .license(new License()
                                .name(messageResolver.getMessage("open.api.info.license.name"))))

                .addSecurityItem(
                        new SecurityRequirement()
                                .addList(SECURITY_SCHEME_NAME))

                .components(
                        new Components()
                                .addSecuritySchemes(
                                        SECURITY_SCHEME_NAME,
                                        new SecurityScheme()
                                                .name(SECURITY_SCHEME_NAME)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme(SECURITY_SCHEME)
                                                .bearerFormat(SECURITY_BEARER_FORMAT)));
    }
}