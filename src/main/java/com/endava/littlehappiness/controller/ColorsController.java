package com.endava.littlehappiness.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.Routes;
import com.endava.littlehappiness.service.impl.ColorsServiceImpl;

import lombok.RequiredArgsConstructor;

/**
 * Handles all the API Calls requests related to the Colors Entity and provides
 * various methods to interact with Colors Service
 */
@RestController
@RequestMapping(Routes.REQUEST_MAPPING_COLORS)
@RequiredArgsConstructor
public class ColorsController {

	private final ColorsServiceImpl colorsService;

	/**
	 * handles the request to fetch all the colors
	 * 
	 * @return ResponseEntity<ApiResponse<List<ColorsDTO>>> response containing the
	 *         ApiResponse
	 */
	@GetMapping
	public ResponseEntity<ApiResponse<List<ColorsDTO>>> getListOfColors() {
		return new ResponseEntity<>(colorsService.getListOfColors(), HttpStatus.OK);
	}

}
