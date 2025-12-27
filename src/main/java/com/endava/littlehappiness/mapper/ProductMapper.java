package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.ProductDTO;
import com.endava.littlehappiness.entities.Product;

@Component
public class ProductMapper {
	public ProductDTO toProductDTO(Product product) {
		ProductDTO dto = new ProductDTO();
		dto.setDescription(product.getDescription());
		dto.setId(product.getId());
		dto.setMaxBuyQuantity(product.getMaxBuyQuantity());
		dto.setMinBuyQuantity(product.getMinBuyQuantity());
		dto.setName(product.getName());
		dto.setBrand(product.getBrand());

		dto.setGender(product.getGender());
		dto.setStatus(product.getStatus());
		dto.setCreatedOn(product.getCreatedOn());
		return dto;
	}

	public Product toProduct(ProductDTO dto) {
		Product product = new Product();
		product.setDescription(dto.getDescription());
		product.setId(dto.getId());
		product.setMaxBuyQuantity(dto.getMaxBuyQuantity());
		product.setMinBuyQuantity(dto.getMinBuyQuantity());
		product.setName(dto.getName());
		product.setBrand(dto.getBrand());

		product.setGender(dto.getGender());
		product.setStatus(dto.getStatus());
		product.setCreatedOn(dto.getCreatedOn());
		return product;
	}
}
