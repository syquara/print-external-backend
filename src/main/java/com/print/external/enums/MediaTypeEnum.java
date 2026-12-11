package com.print.external.enums;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
@Schema(
        description = """
                Defines the media type used for printing.

                STATIONERY           -> Plain paper.
                PHOTOGRAPHIC_GLOSSY -> Glossy photo paper.
                STATIONERY_INKJET   -> Paper specifically designed for inkjet printers.
                """)
public enum MediaTypeEnum {

    @Schema(description = "Plain paper")
    STATIONERY("Stationery"),

    @Schema(description = "Glossy photo paper")
    PHOTOGRAPHIC_GLOSSY("PhotographicGlossy"),

    @Schema(description = "Paper specifically designed for inkjet printers")
    STATIONERY_INKJET("StationeryInkjet");

    private final String value;

}
