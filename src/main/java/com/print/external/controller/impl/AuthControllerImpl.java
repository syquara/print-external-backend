package com.print.external.controller.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.print.external.controller.IAuthController;
import com.print.external.dto.auth.LoginRequestDTO;
import com.print.external.dto.auth.LoginResponseDTO;
import com.print.external.service.IAuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AuthControllerImpl implements IAuthController {

	private final IAuthService authService;

	@Override
	public ResponseEntity<LoginResponseDTO> login(LoginRequestDTO request) {

	    LoginResponseDTO data = authService.login(request);

	    return ResponseEntity.ok().body(data);
	}
	
}
