package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.entities.Users;

@Component
public class UsersMapper {
	public UsersDTO toUsersDTO(Users user) {
		UsersDTO dto = new UsersDTO();
		dto.setEmail(user.getEmail());
		dto.setHashedPassword(user.getHashedPassword());
		dto.setId(user.getId());
		dto.setMobileNo(user.getMobileNo());
		dto.setName(user.getName());
		dto.setRole(user.getRole());

		dto.setStatus(user.getStatus());
		dto.setCreatedOn(user.getCreatedOn());
		dto.setUpdatedOn(user.getUpdatedOn());
		return dto;
	}

	public Users toUsers(UsersDTO dto) {
		Users user = new Users();
		user.setEmail(dto.getEmail());
		user.setHashedPassword(dto.getHashedPassword());
		user.setId(dto.getId());
		user.setMobileNo(dto.getMobileNo());
		user.setName(dto.getName());
		user.setRole(dto.getRole());
		user.setStatus(dto.getStatus());

		user.setCreatedOn(dto.getCreatedOn());
		user.setUpdatedOn(dto.getUpdatedOn());
		return user;
	}
}
