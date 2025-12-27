package com.endava.littlehappiness.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.entities.Colors;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.ColorsRepository;
import com.endava.littlehappiness.service.ColorsService;

import lombok.RequiredArgsConstructor;

/**
 * Handles all the requests related to Color entity. Also stores, updates and
 * provides the required data . It implements the ColorsService interface
 */
@Service
@RequiredArgsConstructor
public class ColorsServiceImpl implements ColorsService {

	private final ColorsRepository colorsRepository;
	private final ColorsMapper colorsMapper;

	/**
	 * Fetches the list of colors from the repository and returns it.
	 * 
	 * @return ApiResponse<List<ColorsDTO>> - for success ApiResponse of List of
	 *         color names - for failure string containing the error message.
	 */
	@Override
	public ApiResponse<List<ColorsDTO>> getListOfColors() {
		List<Colors> colorsList = colorsRepository.findAll();
		if (colorsList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.COLORS_FETCH_FAIL.getValue());
		return ApiResponse.success(ConstantLiterals.COLORS_FETCHED_SUCCESS.getValue(),
				colorsList.stream().map(colorsMapper::toColorsDTO).toList());
	}
}
