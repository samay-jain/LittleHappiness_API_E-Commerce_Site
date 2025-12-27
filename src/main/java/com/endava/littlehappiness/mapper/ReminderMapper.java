package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.ReminderDTO;
import com.endava.littlehappiness.entities.Reminder;

@Component
public class ReminderMapper {
	public ReminderDTO toReminderDTO(Reminder reminder) {
		ReminderDTO dto = new ReminderDTO();
		dto.setId(reminder.getId());
		return dto;
	}

	public Reminder toReminder(ReminderDTO dto) {
		Reminder reminder = new Reminder();
		reminder.setId(dto.getId());
		return reminder;
	}
}
