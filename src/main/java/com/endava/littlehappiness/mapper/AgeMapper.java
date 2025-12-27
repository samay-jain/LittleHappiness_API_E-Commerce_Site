package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.AgeDTO;
import com.endava.littlehappiness.entities.Age;

@Component
public class AgeMapper {
	public AgeDTO toAgeDTO(Age age) {
		AgeDTO dto = new AgeDTO();
		dto.setId(age.getId());
		dto.setAgeGroup(age.getAgeGroup());
		return dto;
	}

	public Age toAge(AgeDTO dto) {
		Age age = new Age();
		age.setId(dto.getId());
		age.setAgeGroup(dto.getAgeGroup());
		return age;
	}
}
