package com.endava.littlehappiness.service;

import java.util.List;

import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface UsersService {
	public ApiResponse<UsersDTO> getUserByEmail();
	public ApiResponse<List<UsersDTO>> getAllUsers();
	public ApiResponse<Boolean> addNewUser(UsersDTO dto);
	public ApiResponse<Boolean> editUser(UsersDTO dto);
	public ApiResponse<Boolean> deleteUser(long id);
}
