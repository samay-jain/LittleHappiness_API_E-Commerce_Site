package com.endava.littlehappiness.service;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface MailSenderService {
	public ApiResponse<String> sendEmailWithHtmlBodyForOrderConfirmation(OrdersDTO order);
}
