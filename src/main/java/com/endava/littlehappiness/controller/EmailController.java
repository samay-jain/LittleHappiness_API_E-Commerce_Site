package com.endava.littlehappiness.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.endava.littlehappiness.dtos.OrdersDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.MailSenderServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * handles all the API Calls requests related to Email and provides methods to
 * interact with Email Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_EMAIL)
@RequiredArgsConstructor
public class EmailController {

	private final MailSenderServiceImpl mailSenderService;

	/**
	 * Handles the request to sent an email with embedded html code in it
	 * 
	 * @param order Order data object
	 * @return ResponseEntity<ApiResponse<String>> response containing the
	 *         ApiResponse
	 */
	@PostMapping
	public ResponseEntity<ApiResponse<String>> sentHtmlEmbeddedEmail(@RequestBody OrdersDTO order) {
		return new ResponseEntity<>(
				mailSenderService.sendEmailWithHtmlBodyForOrderConfirmation(order), HttpStatus.OK);
	}
}
