package com.print.external.controller.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.print.external.controller.IUserController;
import com.print.external.dto.UserDTO;
import com.print.external.service.IUserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements IUserController {

	private final IUserService userService;

	@Override
	public ResponseEntity<UserDTO> login(@Valid UserDTO request) {
		UserDTO data = userService.create(request);
		return ResponseEntity.status(201).body(data);
	}
	
}
