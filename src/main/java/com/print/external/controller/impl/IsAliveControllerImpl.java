package com.print.external.controller.impl;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.print.external.controller.IIsAliveController;
import com.print.external.dto.response.ResponseDTO;

@RestController
public class IsAliveControllerImpl implements IIsAliveController {

	@Override
	public ResponseEntity<ResponseDTO> isAlive() {
		return ResponseEntity.ok().body(new ResponseDTO(true, LocalDateTime.now()));
	}

}
