package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the paper source used for printing.

                AUTO -> CUPS automatically selects the best available paper tray.
                MAIN -> Explicitly uses the printer's main paper tray.
                """)
public enum InputSlotEnum {

    @Schema(description = "Automatic paper tray selection")
    AUTO("Auto"),

    @Schema(description = "Uses the printer's main paper tray")
    MAIN("Main");

    private final String value;

}
