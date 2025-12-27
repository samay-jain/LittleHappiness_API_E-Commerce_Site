package com.endava.littlehappiness.service;

import com.endava.littlehappiness.dtos.CartDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface CartService {
	public ApiResponse<CartDTO> getCartById(long userId);
}
