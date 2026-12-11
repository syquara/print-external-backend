package com.print.external.service.impl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import com.print.external.dto.request.PrintingDTO;
import com.print.external.enums.ColorModelEnum;
import com.print.external.enums.CupsPrintQualityEnum;
import com.print.external.enums.DuplexEnum;
import com.print.external.enums.InputSlotEnum;
import com.print.external.enums.MediaTypeEnum;
import com.print.external.enums.OutputBinEnum;
import com.print.external.enums.PageSizeEnum;
import com.print.external.exception.BusinessException;
import com.print.external.i18n.MessageResolver;
import com.print.external.service.PrintingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "print.provider", havingValue = "cups")
public class CupsPrintService implements PrintingService {

	private final MessageResolver messageResolver;
	
	@Override
	public String print(PrintingDTO request) {
		Path fileTemp = null;

		try {

			// Remove eventual prefix: data:application/pdf;base64,
			String base64 = request.getBase64File();

			if (base64.contains(",")) {
				base64 = base64.substring(base64.indexOf(",") + 1);
			}

			byte[] bytes = Base64.getDecoder().decode(base64);

			String extension = getExtension(request.getFileName());

			fileTemp = Files.createTempFile("print-", extension);

			Files.write(fileTemp, bytes);

			List<String> comando = new ArrayList<>();

			comando.add("lp");

			comando.add("-d");
			comando.add("Brother_DCP_T530DW");

			comando.add("-n");
			comando.add(String.valueOf(Optional.ofNullable(request.getCopies()).orElse(1)));

			comando.add("-o");
			comando.add("PageSize=" + Optional.ofNullable(request.getPageSize()).orElse(PageSizeEnum.A4).getValue());

			comando.add("-o");
			comando.add("InputSlot=" + Optional.ofNullable(request.getInputSlot()).orElse(InputSlotEnum.AUTO).getValue());

			comando.add("-o");
			comando.add("MediaType=" + Optional.ofNullable(request.getMediaType()).orElse(MediaTypeEnum.STATIONERY).getValue());

			comando.add("-o");
			comando.add("cupsPrintQuality=" + Optional.ofNullable(request.getCupsPrintQuality()).orElse(CupsPrintQualityEnum.DRAFT).getValue());

			comando.add("-o");
			comando.add("ColorModel=" + Optional.ofNullable(request.getColorModel()).orElse(ColorModelEnum.GRAY).getValue());
			
			comando.add("-o");
			comando.add("Duplex=" + Optional.ofNullable(request.getDuplex()).orElse(DuplexEnum.NONE).getValue());
			
			comando.add("-o");
			comando.add("outputBin=" + Optional.ofNullable(request.getOutputBin()).orElse(OutputBinEnum.FACE_UP).getValue());

			comando.add(fileTemp.toAbsolutePath().toString());

			Process process = new ProcessBuilder(comando).start();

			int exitCode = process.waitFor();

			String erro = new String(process.getErrorStream().readAllBytes());

			if (exitCode != 0) {
				throw new BusinessException(messageResolver.getMessage("error.send.printing", erro));
			}

			return messageResolver.getMessage("success.printing");

		} catch (Exception e) {

			throw new BusinessException(messageResolver.getMessage("error.processing.flow", e));

		} finally {

			if (fileTemp != null) {
				try {
					Files.deleteIfExists(fileTemp);
				} catch (Exception ignored) {
				}
			}
		}
	}

	private String getExtension(String fileName) {

		if (fileName == null || !fileName.contains(".")) {
			return ".pdf";
		}

		return fileName.substring(fileName.lastIndexOf("."));
	}
	
}
