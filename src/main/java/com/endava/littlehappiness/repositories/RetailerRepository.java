package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Retailer;

@Repository
public interface RetailerRepository extends JpaRepository<Retailer, Long>{

}
