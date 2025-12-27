package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.entities.Age;

class AgeMapperTest {

	private AgeMapper ageMapper;

	@BeforeEach
	void setUp() {
		ageMapper = new AgeMapper();
	}

	@Test
	void testToAgeDTO() {
		Age age = new Age();
		age.setId(1L);
		age.setAgeGroup("3-5");

		AgeDTO dto = ageMapper.toAgeDTO(age);
		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("3-5", dto.getAgeGroup());
	}

	@Test
	void testToAge() {
		AgeDTO dto = new AgeDTO();
		dto.setId(2L);
		dto.setAgeGroup("6-8");

		Age age = ageMapper.toAge(dto);
		assertNotNull(age);
		assertEquals(2L, age.getId());
		assertEquals("6-8", age.getAgeGroup());
	}
}
