package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.ReminderDTO;
import com.endava.littlehappiness.entities.Reminder;

class ReminderMapperTest {

	private ReminderMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new ReminderMapper();
	}

	@Test
	void testToReminderDTO() {
		Reminder reminder = new Reminder();
		reminder.setId(1L);

		ReminderDTO dto = mapper.toReminderDTO(reminder);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
	}

	@Test
	void testToReminder() {
		ReminderDTO dto = new ReminderDTO();
		dto.setId(2L);

		Reminder reminder = mapper.toReminder(dto);
		assertNotNull(reminder);
		assertEquals(2L, reminder.getId());
	}
}
