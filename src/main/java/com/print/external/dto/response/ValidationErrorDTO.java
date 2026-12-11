package com.print.external.dto.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(name = "ValidationErrorResponse", description = "Represents a validation error response returned by the API.")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ValidationErrorDTO(

	        @Schema(
	                description = "Indicates whether the operation was completed successfully.",
	                example = "false")
	        boolean success,
	
	        @Schema(
	                description = "User-friendly message describing the validation error.",
	                example = "Validation error.")
	        String message,
	
	        @Schema(
	                description = "List of validation errors associated with request fields.",
	                example = """
	                        [
	                          {
	                            "field": "fileName",
	                            "message": "The file name must be provided."
	                          }
	                        ]
	                        """)
	        List<FieldErrorDTO> errors
        ) {

}
