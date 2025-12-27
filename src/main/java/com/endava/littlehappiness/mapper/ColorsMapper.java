package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.ColorsDTO;
import com.endava.littlehappiness.entities.Colors;

@Component
public class ColorsMapper {
	public ColorsDTO toColorsDTO(Colors color) {
		ColorsDTO dto = new ColorsDTO();
		dto.setColor(color.getColor());
		dto.setId(color.getId());
		return dto;
	}

	public Colors toColors(ColorsDTO dto) {
		Colors colors = new Colors();
		colors.setColor(dto.getColor());
		colors.setId(dto.getId());
		return colors;
	}
}
