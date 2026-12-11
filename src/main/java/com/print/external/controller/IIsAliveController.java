package com.print.external.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.print.external.dto.response.ErrorDTO;
import com.print.external.dto.response.ResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Health Check", description = "Endpoints responsible for checking API availability.")
@RequestMapping(value = "/isAlive", produces = MediaType.APPLICATION_JSON_VALUE)
public interface IIsAliveController {

    @Operation(
    		summary = "Check API availability",
    		description = """
    		        Endpoint used to verify API availability.

    		        This endpoint does not require authentication.
    		        """)
    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "API available",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ResponseDTO.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "success": true,
                                              "data": "2026-06-25T22:10:00"
                                            }
                                            """))),

            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorDTO.class)))
    })
    @GetMapping
    ResponseEntity<ResponseDTO> isAlive();

}
