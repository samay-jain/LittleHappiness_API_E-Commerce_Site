package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Users;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long>{
	
	public Users getUsersByEmail(String email);
	public Users getUsersByMobileNo(String mobileNo);
}
