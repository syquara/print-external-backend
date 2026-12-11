package com.print.external.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.print.external.dto.auth.LoginRequestDTO;
import com.print.external.dto.auth.LoginResponseDTO;
import com.print.external.entity.UserEntity;
import com.print.external.exception.UnauthorizedException;
import com.print.external.repository.UserRepository;
import com.print.external.security.JwtService;
import com.print.external.service.IAuthService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AuthService implements IAuthService {

	private final JwtService jwtService;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	@Override
	public LoginResponseDTO login(LoginRequestDTO request) {
		
		UserEntity user = userRepository.findByLogin(request.getUsername()).orElse(null);

		if (user == null) {
			throw new UnauthorizedException();
		}

		if (!Boolean.TRUE.equals(user.getActive())) {
			throw new UnauthorizedException();
		}

		if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new UnauthorizedException();
		}

		String token = jwtService.generateToken(user);
		
		return new LoginResponseDTO(token);
	}

}
