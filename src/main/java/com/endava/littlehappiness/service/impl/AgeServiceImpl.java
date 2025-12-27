package com.endava.littlehappiness.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.entities.Age;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.AgeRepository;
import com.endava.littlehappiness.service.AgeService;

import lombok.RequiredArgsConstructor;

/**
 * handles all the requests related to Age entity and provides various methods
 * for performing the CRUD operation It implements AgeService interface
 */
@Service
@RequiredArgsConstructor
public class AgeServiceImpl implements AgeService {

	private final AgeRepository ageRepository;
	private final AgeMapper ageMapper;

	/**
	 * Fetches the list of all age and returns it
	 * 
	 * @return ApiResponse<List<AgeDTO>> - for success ApiResponse containing List
	 *         of all Age data objects - for failure ApiResponse containing an error
	 *         message
	 */
	@Override
	public ApiResponse<List<AgeDTO>> getListOfAllAge() {
		List<Age> ageList = ageRepository.findAll();
		if (ageList.isEmpty())
			return ApiResponse.failure(ConstantLiterals.AGELIST_FETCH_FAIL.getValue());

		return ApiResponse.success(ConstantLiterals.AGELIST_FETCHED_SUCCESS.getValue(),
				ageList.stream().map(ageMapper::toAgeDTO).toList());
	}
}
