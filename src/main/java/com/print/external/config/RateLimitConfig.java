package com.print.external.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "rate-limit")
public class RateLimitConfig {

	private Login login = new Login();
	private Print print = new Print();

	@Getter
	@Setter
	public static class Login {

		private Long capacity;
		private Long duration;
	}

	@Getter
	@Setter
	public static class Print {

		private Long capacity;
		private Long duration;
	}
}
