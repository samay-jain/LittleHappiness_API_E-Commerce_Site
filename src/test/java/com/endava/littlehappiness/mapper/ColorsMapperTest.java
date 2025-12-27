package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.entities.Colors;

class ColorsMapperTest {

	private ColorsMapper colorsMapper;

	@BeforeEach
	void setUp() {
		colorsMapper = new ColorsMapper();
	}

	@Test
	void testToColorsDTO() {
		Colors color = new Colors();
		color.setId(1L);
		color.setColor("Red");

		ColorsDTO dto = colorsMapper.toColorsDTO(color);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("Red", dto.getColor());
	}

	@Test
	void testToColors() {
		ColorsDTO dto = new ColorsDTO();
		dto.setId(2L);
		dto.setColor("Blue");

		Colors color = colorsMapper.toColors(dto);
		assertNotNull(color);
		assertEquals(2L, color.getId());
		assertEquals("Blue", color.getColor());
	}
}
