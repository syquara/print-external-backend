package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the paper size used for printing.

                Available paper sizes may vary depending on the configured printer.
                """)
public enum PageSizeEnum {

    @Schema(description = "A4 paper (210 x 297 mm)")
    A4("A4"),

    @Schema(description = "A5 paper (148 x 210 mm)")
    A5("A5"),

    @Schema(description = "A6 paper (105 x 148 mm)")
    A6("A6"),

    @Schema(description = "Letter paper")
    LETTER("Letter"),

    @Schema(description = "Legal paper")
    LEGAL("Legal"),

    @Schema(description = "Oficio paper")
    OFICIO("Oficio"),

    @Schema(description = "DL envelope")
    ENV_DL("EnvDL"),

    @Schema(description = "C5 envelope")
    ENV_C5("EnvC5"),

    @Schema(description = "Monarch envelope")
    ENV_MONARCH("EnvMonarch"),

    @Schema(description = "No. 10 envelope")
    ENV_10("Env10"),

    @Schema(description = "4 x 6 photo paper")
    PHOTO_4X6("4x6"),

    @Schema(description = "5 x 7 photo paper")
    PHOTO_5X7("5x7"),

    @Schema(description = "5 x 8 photo paper")
    PHOTO_5X8("5x8"),

    @Schema(description = "Executive paper size")
    EXECUTIVE("Executive"),

    @Schema(description = "German Legal fanfold paper")
    FAN_FOLD_GERMAN_LEGAL("FanFoldGermanLegal");

    private final String value;

}
