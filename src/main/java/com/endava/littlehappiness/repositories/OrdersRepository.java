package com.endava.littlehappiness.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Orders;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long>{
	public List<Orders> findByUserId(long userId);
}
