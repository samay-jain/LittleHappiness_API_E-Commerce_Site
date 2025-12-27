package com.endava.littlehappiness.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.AgeServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * Handles all API Call requests related to the Age entity and provides methods
 * to interact with Age Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_AGE)
@RequiredArgsConstructor
public class AgeController {

	private final AgeServiceImpl ageService;

	/**
	 * Handles the request to fetch list of Age data objects
	 * 
	 * @return ResponseEntity<ApiResponse<List<AgeDTO>>> response containing the
	 *         ApiResponse
	 */
	@GetMapping
	public ResponseEntity<ApiResponse<List<AgeDTO>>> getListOfAgeGroups() {
		return new ResponseEntity<>(ageService.getListOfAllAge(), HttpStatus.OK);
	}

}
