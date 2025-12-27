package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.OrderProductAgeColorImage;

@Repository
public interface OrderProductAgeColorRepository extends JpaRepository<OrderProductAgeColorImage, Long>{

}
