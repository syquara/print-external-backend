package com.print.external.dto.request;

import com.print.external.enums.ColorModelEnum;
import com.print.external.enums.CupsPrintQualityEnum;
import com.print.external.enums.DuplexEnum;
import com.print.external.enums.InputSlotEnum;
import com.print.external.enums.MediaTypeEnum;
import com.print.external.enums.OutputBinEnum;
import com.print.external.enums.PageSizeEnum;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
@Schema(name = "PrintingRequest", description = "Request object containing all parameters required for document printing.")
public class PrintingDTO {

	@NotBlank(message = "{validation.printingDTO.fileName.notBlank}")
    @Schema(
            description = "Original file name.",
            example = "contract.pdf",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String fileName;

	@NotBlank(message = "{validation.printingDTO.base64File.notBlank}")
    @Schema(
            description = """
                    Base64-encoded file content.

			        The content may be provided as raw Base64:
			
			        JVBERi0xLjQK...
			
			        or with the data URI scheme prefix:
			
			        data:application/pdf;base64,JVBERi0xLjQK...
                    """,
            example = "JVBERi0xLjQKJcfsj6IKNSAwIG9iago8PAovVHlwZSAvUGFnZQ==",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String base64File;
	
	@Min(value = 1, message = "{validation.printingDTO.copies.min}")
	@Schema(
    		description = "Number of copies to be printed.",
            example = "1",
            defaultValue = "1",
            minimum = "1")
    private int copies;

    @Schema(
    		description = "Paper size used for printing.",
            example = "A4",
            allowableValues = {
                    "A4",
                    "A5",
                    "A6",
                    "Letter",
                    "Legal",
                    "Oficio"
            })
    private PageSizeEnum pageSize;

    @Schema(
    		description = "Paper source.",
            example = "AUTO",
            allowableValues = {
                    "AUTO",
                    "MAIN"
            })
    private InputSlotEnum inputSlot;

    @Schema(
    		description = "Media type used for printing.",
            example = "STATIONERY",
            allowableValues = {
                    "STATIONERY",
                    "PHOTOGRAPHIC_GLOSSY",
                    "STATIONERY_INKJET",
                    "BROTHER_BP71"
            })
    private MediaTypeEnum mediaType;

    @Schema(
    		description = "Print quality.",
            example = "NORMAL",
            allowableValues = {
                    "DRAFT",
                    "NORMAL",
                    "HIGH"
            })
    private CupsPrintQualityEnum cupsPrintQuality;

    @Schema(
    		description = "Duplex printing mode.",
            example = "GRAY",
            allowableValues = {
                    "RGB",
                    "GRAY"
            })
    private ColorModelEnum colorModel;

    @Schema(
    		description = "Duplex printing configuration.",
            example = "NONE",
            allowableValues = {
                    "NONE",
                    "DUPLEX_NO_TUMBLE",
                    "DUPLEX_TUMBLE"
            })
    private DuplexEnum duplex;

    @Schema(
    		description = "Paper output tray.",
            example = "FACE_UP",
            allowableValues = {
                    "FACE_UP"
            })
    private OutputBinEnum outputBin;

}
