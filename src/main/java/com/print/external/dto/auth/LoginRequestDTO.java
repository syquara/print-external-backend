package com.print.external.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "LoginRequest", description = "Request object used for user authentication.")
public class LoginRequestDTO {

    @Schema(
            description = "Username.",
            example = "admin",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String username;

    @Schema(
            description = "Password.",
            example = "admin123",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;

}
