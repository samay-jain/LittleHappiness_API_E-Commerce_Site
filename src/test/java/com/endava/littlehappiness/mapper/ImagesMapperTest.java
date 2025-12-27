package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.ImagesDTO;
import com.endava.littlehappiness.entities.Images;

class ImagesMapperTest {

	private ImagesMapper imagesMapper;

	@BeforeEach
	void setUp() {
		imagesMapper = new ImagesMapper();
	}

	@Test
	void testToImagesDTO() {
		Images images = new Images();
		images.setId(1L);
		images.setImage(new byte[] { 1, 2, 3 });
		images.setName("sample_image1.png");
		images.setType("image/png");

		ImagesDTO dto = imagesMapper.toImagesDTO(images);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertArrayEquals(new byte[] { 1, 2, 3 }, dto.getImage());
		assertEquals("sample_image1.png", dto.getName());
		assertEquals("image/png", dto.getType());
	}

	@Test
	void testToImages() {
		ImagesDTO dto = new ImagesDTO();
		dto.setId(2L);
		dto.setImage(new byte[] { 4, 5, 6 });
		dto.setName("sample_image2.jpg");
		dto.setType("image/jpeg");

		Images images = imagesMapper.toImages(dto);

		assertNotNull(images);
		assertEquals(2L, images.getId());
		assertArrayEquals(new byte[] { 4, 5, 6 }, images.getImage());
		assertEquals("sample_image2.jpg", images.getName());
		assertEquals("image/jpeg", images.getType());
	}
}
