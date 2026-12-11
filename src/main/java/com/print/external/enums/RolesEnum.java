package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the roles of users.

		        ROLE_ADMIN -> Admin role.
		        ROLE_USER -> User role.
                """)
public enum RolesEnum {

    @Schema(description = "Admin role")
    ROLE_ADMIN,
    

    @Schema(description = "User role")
    ROLE_USER;

    

}
