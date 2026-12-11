package com.print.external.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.print.external.dto.UserDTO;
import com.print.external.dto.response.ErrorDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "User", description = "Endpoint responsible for user management")
@RequestMapping(value = "v1/user", produces = MediaType.APPLICATION_JSON_VALUE)
public interface IUserController {

    @Operation(
    		summary = "Create a new user",
    		description = """
    		        Creates a new user in the system.

    		        This endpoint requires administrative privileges.

    		        The user will be created with the roles provided in the request.
    		        """)
    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Operation completed successfully"),
            @ApiResponse(
                    responseCode = "401",
               		description = "Invalid username or password"),
            @ApiResponse(
                    responseCode = "403",
                    description = "User is not authorized"),
            @ApiResponse(
                    responseCode = "409",
                    description = "User already exists"),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorDTO.class)))
    })
    @PostMapping
    ResponseEntity<UserDTO> login(@Valid @RequestBody UserDTO request);

}
