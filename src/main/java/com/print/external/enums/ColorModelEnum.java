package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the printing mode.

		        RGB  -> Color printing.
		        GRAY -> Grayscale printing.
                """)
public enum ColorModelEnum {

    @Schema(description = "Color printing.")
    RGB("RGB"),

    @Schema(description = "Grayscale printing.")
    GRAY("Gray");

    private final String value;

}
