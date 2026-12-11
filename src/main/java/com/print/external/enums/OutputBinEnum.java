package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the printer output tray.

                FACE_UP -> Paper is delivered to the printer's front output tray.
                """)
public enum OutputBinEnum {

    @Schema(description = "Printer front output tray")
    FACE_UP("FaceUp");

    private final String value;

}
