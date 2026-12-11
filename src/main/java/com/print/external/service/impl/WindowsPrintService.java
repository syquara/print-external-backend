package com.print.external.service.impl;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import com.print.external.dto.request.PrintingDTO;
import com.print.external.i18n.MessageResolver;
import com.print.external.service.PrintingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@ConditionalOnProperty(name = "print.provider", havingValue = "windows")
public class WindowsPrintService implements PrintingService {

	private final MessageResolver messageResolver;
	
	@Override
	public String print(PrintingDTO request) {

		return messageResolver.getMessage("success.printing");
	}
	
}
