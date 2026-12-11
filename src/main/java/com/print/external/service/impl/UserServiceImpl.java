package com.print.external.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.print.external.dto.UserDTO;
import com.print.external.entity.RoleEntity;
import com.print.external.entity.UserEntity;
import com.print.external.exception.ExistingRecordException;
import com.print.external.i18n.MessageResolver;
import com.print.external.mapper.UserMapper;
import com.print.external.repository.RoleRepository;
import com.print.external.repository.UserRepository;
import com.print.external.service.IUserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements IUserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final MessageResolver messageResolver;
	private final UserMapper userMapper;

	@SuppressWarnings("null")
	@Override
	public UserDTO create(UserDTO request) {
		
		UserEntity user = userRepository.findByLogin(request.login()).orElse(null);
		
		if(user != null) {
			throw new ExistingRecordException(messageResolver.getMessage("error.exception.existingRecord", request.login()));
		}

		Optional<List<RoleEntity>> roles = roleRepository.findByNameIn(user.getRoles());
		if (!roles.isPresent() || roles.isEmpty()) {
		    throw new ExistingRecordException(messageResolver.getMessage("error.exception.noExistingRecord"));
		}		
		
		UserEntity entity = userMapper.toEntity(request);
		entity.setActive(true);
		entity.setCreatedAt(LocalDateTime.now());
		
		entity = userRepository.save(entity);
		
		return userMapper.toDTO(entity);
	}

}
