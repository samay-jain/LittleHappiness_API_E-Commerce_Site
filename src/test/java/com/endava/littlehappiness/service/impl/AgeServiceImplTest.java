package com.endava.littlehappiness.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.entities.Age;
import com.endava.littlehappiness.mapper.AgeMapper;
import com.endava.littlehappiness.models.ApiResponse;
import com.endava.littlehappiness.models.ConstantLiterals;
import com.endava.littlehappiness.repositories.AgeRepository;

@ExtendWith(MockitoExtension.class)
class AgeServiceImplTest {
	@Mock
	private AgeRepository ageRepository;

	@Mock
	private AgeMapper ageMapper;

	@InjectMocks
	private AgeServiceImpl ageService;

	private Age age1, age2;
	private AgeDTO ageDTO1, ageDTO2;

	@BeforeEach
	void setUp() {
		age1 = new Age();
		age1.setId(1);
		age2 = new Age();
		age2.setId(2);

		ageDTO1 = new AgeDTO();
		ageDTO1.setId(1);
		ageDTO2 = new AgeDTO();
		ageDTO2.setId(2);
	}

	@Test
	void testGetListOfAllAgeEmptyAgeList() {
		ApiResponse<List<AgeDTO>> response = ageService.getListOfAllAge();

		assertFalse(response.success());
		assertEquals(ConstantLiterals.AGELIST_FETCH_FAIL.getValue(), response.message());
	}

	@Test
	void testGetListOfAllAgeSuccess() {
		when(ageRepository.findAll()).thenReturn(List.of(age1, age2));
		when(ageMapper.toAgeDTO(age1)).thenReturn(ageDTO1);
		when(ageMapper.toAgeDTO(age2)).thenReturn(ageDTO2);

		ApiResponse<List<AgeDTO>> response = ageService.getListOfAllAge();

		assertNotNull(response);
		assertTrue(response.success());
		assertEquals(ConstantLiterals.AGELIST_FETCHED_SUCCESS.getValue(), response.message());
		assertEquals(2, response.data().size());

		verify(ageRepository, times(1)).findAll();
		verify(ageMapper, times(1)).toAgeDTO(age1);
		verify(ageMapper, times(1)).toAgeDTO(age2);
	}

	@Test
	void testGetListOfAllAgeFailureEmptyList() {
		when(ageRepository.findAll()).thenReturn(Collections.emptyList());

		ApiResponse<List<AgeDTO>> response = ageService.getListOfAllAge();

		assertNotNull(response);
		assertFalse(response.success());
		assertEquals(ConstantLiterals.AGELIST_FETCH_FAIL.getValue(), response.message());
		assertNull(response.data());

		verify(ageRepository, times(1)).findAll();
		verifyNoInteractions(ageMapper);
	}

	@Test
	void testGetListOfAllAgeException() {
		when(ageRepository.findAll()).thenThrow(new RuntimeException("Database Error"));
		Exception exception = assertThrows(RuntimeException.class, () -> ageService.getListOfAllAge());

		assertEquals("Database Error", exception.getMessage());

		verify(ageRepository, times(1)).findAll();
		verifyNoInteractions(ageMapper);
	}
}
