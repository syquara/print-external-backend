package com.print.external.service;

import com.print.external.dto.request.PrintingDTO;

public interface PrintingService {
	
	public String print(PrintingDTO parametrosImpressao);

}
