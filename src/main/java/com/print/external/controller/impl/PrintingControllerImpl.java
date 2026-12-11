package com.print.external.controller.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.print.external.controller.IPrintingController;
import com.print.external.dto.request.PrintingDTO;
import com.print.external.dto.response.ResponseDTO;
import com.print.external.service.PrintingService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class PrintingControllerImpl implements IPrintingController {

	private final PrintingService printingService;
	
	@Override
	public ResponseEntity<ResponseDTO> print(PrintingDTO request) {
		String data = printingService.print(request);
		return ResponseEntity.ok().body(new ResponseDTO(true, data));
	}
}
