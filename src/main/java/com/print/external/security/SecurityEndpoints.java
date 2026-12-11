package com.print.external.security;

import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;

import lombok.NoArgsConstructor;

@NoArgsConstructor
public final class SecurityEndpoints {

	public static final RequestMatcher PUBLIC =
            new OrRequestMatcher(
                    PathPatternRequestMatcher.withDefaults().matcher("/auth/**"),
                    PathPatternRequestMatcher.withDefaults().matcher("/isAlive/**"),
                    PathPatternRequestMatcher.withDefaults().matcher("/swagger-ui/**"),
                    PathPatternRequestMatcher.withDefaults().matcher("/swagger-ui.html"),
                    PathPatternRequestMatcher.withDefaults().matcher("/v3/api-docs/**")
            );
	
	public static final RequestMatcher ROLE_ADMIN =
            new OrRequestMatcher(
                    PathPatternRequestMatcher.withDefaults().matcher("/v1/print/**")
            );
	
}
