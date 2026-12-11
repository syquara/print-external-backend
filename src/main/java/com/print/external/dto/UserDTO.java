package com.print.external.dto;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.print.external.entity.RoleEntity;
import com.print.external.enums.RolesEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(name = "User", description = "Request object used for user authentication.")
public record UserDTO (
		
		@Schema(hidden = true)
		Long id,

		@Size(max = 100, message = "{validation.userDTO.login.size}")
		@NotBlank(message = "{validation.userDTO.login.notBlank}")
		@Schema(
	            description = "Username.",
	            example = "daniel",
	            maxLength = 100,
	            requiredMode = Schema.RequiredMode.REQUIRED)
	    String login,

	    @Size(max = 100, message = "{validation.userDTO.password.size}")
	    @NotBlank(message = "{validation.userDTO.password.notBlank}")
	    @Schema(
	            description = "Password.",
	            example = "abc123",
	            maxLength = 15,
	            requiredMode = Schema.RequiredMode.REQUIRED)
	    String password,

	    @Size(max = 100, message = "{validation.userDTO.name.size}")
	    @NotBlank(message = "{validation.userDTO.name.notBlank}")
	    @Schema(
	            description = "Name.",
	            example = "Daniel Siquara",
	            maxLength = 200,
	            requiredMode = Schema.RequiredMode.REQUIRED)
	    String name,

	    @Schema(hidden = true)
	    Boolean active,

	    @Schema(hidden = true)
	    LocalDateTime createdAt,
	    
	    @NotEmpty(message = "{validation.userDTO.roles.notBlank}")
	    @Schema(
	            description = "Access roles.",
	            example = "ROLE_USER",
	            allOf = RolesEnum.class,
	            requiredMode = Schema.RequiredMode.REQUIRED)
	    List<@NotNull RoleEntity> roles
		
		){

}
