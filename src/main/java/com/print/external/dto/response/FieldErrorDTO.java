package com.print.external.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Represents a validation error associated with a specific field.")
public record FieldErrorDTO(

			@Schema(description = "Field that caused the validation error.", example = "fileName") 
			String field,
	
			@Schema(description = "Validation error message.", example = "The file name must be provided.") 
			String message

		) {

}