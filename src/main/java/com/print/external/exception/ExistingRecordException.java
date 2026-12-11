package com.print.external.exception;

public class ExistingRecordException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public ExistingRecordException(String message) {
		super(message);
	}
	
	public ExistingRecordException(String message, Exception cause) {
		super(message);
	}

}
