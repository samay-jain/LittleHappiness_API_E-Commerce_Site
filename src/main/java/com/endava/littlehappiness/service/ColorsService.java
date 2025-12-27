package com.endava.littlehappiness.service;

import java.util.List;

import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.models.ApiResponse;

public interface ColorsService {
	
	public ApiResponse<List<ColorsDTO>> getListOfColors();

}
