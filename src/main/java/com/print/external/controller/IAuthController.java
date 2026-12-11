package com.print.external.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.print.external.dto.auth.LoginRequestDTO;
import com.print.external.dto.auth.LoginResponseDTO;
import com.print.external.dto.response.ErrorDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Authentication", description = "Endpoints responsible for user authentication and JWT token issuance.")
@RequestMapping(value = "/auth", produces = MediaType.APPLICATION_JSON_VALUE)
public interface IAuthController {

    @Operation(
            summary = "Authenticate user",
            description = """
				            Authenticates a user using a username and password.
				
				            Upon successful authentication, a JWT token is returned and must be
				            included in subsequent requests using the following header:
				
				            Authorization: Bearer {token}
				            """)
    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "User authenticated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = LoginResponseDTO.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "access_token": "eyJhbGciOiJIUzUxMiJ9..."
                                            }
                                            """))),

            @ApiResponse(
                    responseCode = "401",
               		description = "Invalid username or password",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = ""))),

            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorDTO.class)))
    })
    @PostMapping("/login")
    ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO request);

}
