package com.print.external.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
@Schema(name = "ApiResponse", description = "Standard API response object.")
public record ResponseDTO(

	        @Schema(
	                description = "Indicates whether the operation was completed successfully.",
	                example = "true")
	        boolean success,
	
	        @Schema(
	                description = """
	                        Data returned by the operation.
	
	                        The content may vary depending on the endpoint being called.
	                        """,
	                example = "Document successfully sent to printer")
	        Object data
        ) {

}
