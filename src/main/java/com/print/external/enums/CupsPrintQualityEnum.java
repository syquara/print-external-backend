package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the print quality used.

                DRAFT  -> Economical print quality.
                NORMAL -> Standard print quality.
                HIGH   -> High print quality.
                """)
public enum CupsPrintQualityEnum {

    @Schema(description = "Economical print quality")
    DRAFT("Draft"),

    @Schema(description = "Standard print quality")
    NORMAL("Normal"),

    @Schema(description = "High print quality")
    HIGH("High");

    private final String value;

}
