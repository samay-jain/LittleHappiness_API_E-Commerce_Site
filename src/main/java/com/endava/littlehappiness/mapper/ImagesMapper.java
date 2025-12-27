package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.ImagesDTO;
import com.endava.littlehappiness.entities.Images;

@Component
public class ImagesMapper {
	public ImagesDTO toImagesDTO(Images images) {
		ImagesDTO dto = new ImagesDTO();
		dto.setId(images.getId());
		dto.setImage(images.getImage());
		dto.setName(images.getName());
		dto.setType(images.getType());
		return dto;
	}

	public Images toImages(ImagesDTO dto) {
		Images images = new Images();
		images.setId(dto.getId());
		images.setImage(dto.getImage());
		images.setType(dto.getType());
		images.setName(dto.getName());
		return images;
	}
}
