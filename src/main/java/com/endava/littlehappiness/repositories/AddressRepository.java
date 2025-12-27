package com.endava.littlehappiness.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Address;


@Repository
public interface AddressRepository extends JpaRepository<Address, Long>{
	List<Address> getAllByUserId(long userId);
}
