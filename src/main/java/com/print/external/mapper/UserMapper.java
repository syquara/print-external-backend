package com.print.external.mapper;

import org.mapstruct.Mapper;

import com.print.external.dto.UserDTO;
import com.print.external.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserMapper {

	UserEntity toEntity(UserDTO dto);

	UserDTO toDTO(UserEntity entity);


}
