package com.print.external.dto;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonInclude;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "Role", description = "Request object used to define user roles.")
public record RoleDTO (
		
		@Schema(hidden = true)
		Long id,

	    @NotEmpty(message = "{validation.rolesDTO.name.notBlank}")
	    @Schema(
	            description = "Access roles.",
	            example = "ROLE_USER",
	            requiredMode = Schema.RequiredMode.REQUIRED)
	    Set<@NotNull RoleDTO> name
		
		){

}
