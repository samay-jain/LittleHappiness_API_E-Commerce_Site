package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.ProductAgeColorImage;

@Repository
public interface ProductAgeColorImageRepository extends JpaRepository<ProductAgeColorImage, Long>{

}
