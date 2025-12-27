package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.entities.Colors;
import com.endava.littlehappiness.mapper.ColorsMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.ColorsRepository;

@ExtendWith(MockitoExtension.class)
class ColorsServiceImplTest {

	@Mock
	private ColorsRepository colorsRepository;

	@Mock
	private ColorsMapper colorsMapper;

	@InjectMocks
	private ColorsServiceImpl colorsService;

	private Colors color1;
	private Colors color2;
	private ColorsDTO colorDTO1;
	private ColorsDTO colorDTO2;

	@BeforeEach
	public void setup() {
		color1 = new Colors();
		color1.setId(1);
		color2 = new Colors();
		color2.setId(2);

		colorDTO1 = new ColorsDTO();
		colorDTO1.setId(1);
		colorDTO2 = new ColorsDTO();
		colorDTO2.setId(2);
	}

	@Test
	void testGetListOfColorsSuccess() {
		when(colorsRepository.findAll()).thenReturn(Arrays.asList(color1, color2));
		when(colorsMapper.toColorsDTO(color1)).thenReturn(colorDTO1);
		when(colorsMapper.toColorsDTO(color2)).thenReturn(colorDTO2);

		ApiResponse<List<ColorsDTO>> response = colorsService.getListOfColors();

		assertTrue(response.success());
		assertEquals(ConstantLiterals.COLORS_FETCHED_SUCCESS.getValue(), response.message());
		assertEquals(2, response.data().size());
		assertEquals(1, response.data().get(0).getId());
		assertEquals(2, response.data().get(1).getId());
	}

	@Test
	void testGetListOfColorsFailure() {
		when(colorsRepository.findAll()).thenReturn(Collections.emptyList());

		ApiResponse<List<ColorsDTO>> response = colorsService.getListOfColors();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.COLORS_FETCH_FAIL.getValue(), response.message());
		assertNull(response.data());
	}
}
