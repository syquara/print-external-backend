package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the duplex printing mode.

                NONE               -> Single-sided printing.
                DUPLEX_NO_TUMBLE   -> Double-sided printing using the long-edge binding.
                DUPLEX_TUMBLE      -> Double-sided printing using the short-edge binding.
                """)
public enum DuplexEnum {

    @Schema(description = "Single-sided printing")
    NONE("None"),

    @Schema(description = "Double-sided printing using the long-edge binding")
    DUPLEX_NO_TUMBLE("DuplexNoTumble"),

    @Schema(description = "Double-sided printing using the short-edge binding")
    DUPLEX_TUMBLE("DuplexTumble");

    private final String value;
}
