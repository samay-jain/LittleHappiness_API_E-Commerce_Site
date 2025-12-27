package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{
}
