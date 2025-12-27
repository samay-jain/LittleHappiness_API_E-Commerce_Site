package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Cart;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long>{
	public Cart findByUserId(long userId);
}
