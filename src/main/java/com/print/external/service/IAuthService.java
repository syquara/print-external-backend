package com.print.external.service;

import com.print.external.dto.auth.LoginRequestDTO;
import com.print.external.dto.auth.LoginResponseDTO;

public interface IAuthService {

	public LoginResponseDTO login(LoginRequestDTO request);
	
}
