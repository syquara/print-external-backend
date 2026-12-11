package com.print.external.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(name = "ErrorResponse", description = "Represents an error response returned by the API.")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorDTO(

	        @Schema(
	                description = "Indicates whether the operation was completed successfully.",
	                example = "false")
	        boolean success,
	
	        @Schema(
	                description = "User-friendly message describing the error.",
	                example = "An error occurred while processing the request.")
	        String message,
	
	        @Schema(hidden = true)
	        Exception exception
        ) {

}
