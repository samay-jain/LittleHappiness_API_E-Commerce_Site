package com.endava.littlehappiness.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.endava.littlehappiness.entities.Reminder;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, Long>{

}
