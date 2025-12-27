package com.endava.littlehappiness.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Images;

@Repository
public interface ImagesRepository extends JpaRepository<Images, Long>{
	Optional<Images> findByName(String name);
}
