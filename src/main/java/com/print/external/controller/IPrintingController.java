package com.print.external.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.print.external.dto.request.PrintingDTO;
import com.print.external.dto.response.ErrorDTO;
import com.print.external.dto.response.ValidationErrorDTO;
import com.print.external.dto.response.ResponseDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Printing", description = "Endpoints responsible for sending documents to printers.")
@RequestMapping(value = "/v1/print", produces = MediaType.APPLICATION_JSON_VALUE)
public interface IPrintingController {

    @Operation(
    		summary = "Send document to printer",
    		description = """
    		        Receives a Base64-encoded document and sends it to the printer.

    		        This endpoint requires JWT authentication.

    		        The token must be included in the following header:

    		        Authorization: Bearer {token}
    		        """,
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {

            @ApiResponse(
                    responseCode = "200",
                    description = "Document successfully sent to printer",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ResponseDTO.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "success": true,
                                              "data": "Document successfully sent to printer"
                                            }
                                            """))),
            @ApiResponse(
                    responseCode = "400",
                    description = "Erro de negócio",
                    content = @Content(
            		        mediaType = "application/json",
            		        schema = @Schema(implementation = ValidationErrorDTO.class),
            		        examples = @ExampleObject(
            		                value = """
            		                        {
            		                          "success": false,
            		                          "message": "Base64 file must be provided"
            		                        }
            		                        """))),
            @ApiResponse(
                    responseCode = "401",
                   	description = "Unauthorized user",
            		content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = ""))),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorDTO.class),
                            examples = @ExampleObject(
                                    value = """
                                            {
                                              "success": false,
                                              "message": "Internal error"
                                            }
                                            """)))
    })
    @PostMapping
    ResponseEntity<ResponseDTO> print(@Parameter(description = "Parameters required for document printing.", required = true) @Valid @RequestBody(required = true) PrintingDTO parametrosImpressaoDTO);

}
