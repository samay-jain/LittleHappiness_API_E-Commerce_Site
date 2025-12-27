package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Colors;

@Repository
public interface ColorsRepository extends JpaRepository<Colors, Long>{

}
