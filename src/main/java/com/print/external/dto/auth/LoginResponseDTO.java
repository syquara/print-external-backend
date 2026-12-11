package com.print.external.dto.auth;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Schema(name = "LoginResponse", description = "Response object returned after successful authentication.")
public class LoginResponseDTO {

    @Schema(
            description = """
                    JWT token used to authenticate subsequent API requests.

            		The token must be provided in the following header:

            		Authorization: Bearer {access_token}
                    """,
            example = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJhZG1pbiJ9...")
    private String access_token;

}
