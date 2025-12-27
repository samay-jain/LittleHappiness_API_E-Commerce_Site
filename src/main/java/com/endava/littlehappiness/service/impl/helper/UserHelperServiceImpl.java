package com.endava.littlehappiness.service.impl.helper;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.service.UserHelperServiceInterface;

@Service
public class UserHelperServiceImpl implements UserHelperServiceInterface{
	@Override
	public Users getUser() {
		UserHelperServiceInterface userHelperService = UserHelperServiceInterface::getUserObject;
		return userHelperService.getUser();
	}
}
