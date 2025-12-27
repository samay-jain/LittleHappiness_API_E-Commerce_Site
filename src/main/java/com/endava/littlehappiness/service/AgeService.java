package com.endava.littlehappiness.service;

import java.util.List;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface AgeService {
	
	public ApiResponse<List<AgeDTO>> getListOfAllAge();

}
