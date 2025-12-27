package com.endava.littlehappiness.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.CartItems;

@Repository
public interface CartItemsRepository extends JpaRepository<CartItems, Long>{
	public List<CartItems> findByCartId(long cartId);
	public void deleteAllByCartId(long cartId);
	public boolean existsByCartIdAndProductAgeColorImageId(long cartId, long productAgeColorImageId);
}
