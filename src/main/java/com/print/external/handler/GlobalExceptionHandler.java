package com.print.external.handler;

import java.util.List;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.print.external.dto.response.ErrorDTO;
import com.print.external.dto.response.FieldErrorDTO;
import com.print.external.dto.response.ValidationErrorDTO;
import com.print.external.exception.BusinessException;
import com.print.external.exception.ExistingRecordException;
import com.print.external.exception.UnauthorizedException;
import com.print.external.i18n.MessageResolver;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Order(Ordered.HIGHEST_PRECEDENCE)
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

	private static final String ERROR = "Error: ";
	private static final String VALIDATION_ERROR = "Validation error: ";
	private static final String BUSINESS_EXCEPTION_ERROR = "Business Exception Error: ";
	
	private final MessageResolver messageResolver;
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ValidationErrorDTO> handle(MethodArgumentNotValidException e) {

		log.error(VALIDATION_ERROR, e);

	    List<FieldErrorDTO> erros = e.getBindingResult()
						             .getFieldErrors()
						             .stream()
						             .map(erro -> new FieldErrorDTO(erro.getField(), erro.getDefaultMessage()))
						             .toList();

	    ValidationErrorDTO dto = ValidationErrorDTO.builder()
										           .success(false)
										           .message(messageResolver.getMessage("error.validation"))
										           .errors(erros)
										           .build();

	    return ResponseEntity.badRequest().body(dto);
	}

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorDTO> handle(BusinessException e) {

        log.error(BUSINESS_EXCEPTION_ERROR, e);

        ErrorDTO dto = ErrorDTO.builder()
                               .success(false)
                               .message(e.getLocalizedMessage())
                               .exception(e)
                               .build();

        return ResponseEntity.ok().body(dto);
    }
    
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErrorDTO> handle(UnauthorizedException e) {

        log.error(ERROR, e);

        return ResponseEntity.status(401).build();
    }

    @ExceptionHandler(ExistingRecordException.class)
    public ResponseEntity<ErrorDTO> handle(ExistingRecordException e) {

        log.error(VALIDATION_ERROR, e);
        
        ErrorDTO dto = ErrorDTO.builder()
                .success(false)
                .message(e.getLocalizedMessage())
                .exception(e)
                .build();
        
        return ResponseEntity.status(409).body(dto);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handle(Exception e) {

        log.error(ERROR, e);

        ErrorDTO dto = ErrorDTO.builder()
                               .success(false)
                               .message(messageResolver.getMessage("error.internalError"))
                               .exception(e)
                               .build();

        return ResponseEntity.internalServerError().body(dto);
    }
}
