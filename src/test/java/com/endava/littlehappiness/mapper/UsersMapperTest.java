package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.UsersDTO;
import com.endava.littlehappiness.entities.Users;
import com.endava.littlehappiness.enums.IsActiveStatus;

class UsersMapperTest {

	private UsersMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new UsersMapper();
	}

	@Test
	void testToUsersDTO() {
		Users user = new Users();
		user.setId(1L);
		user.setEmail("samjain@galaxe.com");
		user.setHashedPassword("hashed_password");
		user.setMobileNo("7776884803");
		user.setName("Samay Jain");
		user.setRole("Customer");
		user.setStatus(IsActiveStatus.ACTIVE);
		user.setCreatedOn(LocalDateTime.of(2024, 1, 1, 12, 0));
		user.setUpdatedOn(LocalDateTime.of(2024, 2, 1, 12, 0));

		UsersDTO dto = mapper.toUsersDTO(user);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("samjain@galaxe.com", dto.getEmail());
		assertEquals("hashed_password", dto.getHashedPassword());
		assertEquals("7776884803", dto.getMobileNo());
		assertEquals("Samay Jain", dto.getName());
		assertEquals("Customer", dto.getRole());
		assertEquals(IsActiveStatus.ACTIVE, dto.getStatus());
		assertEquals(LocalDateTime.of(2024, 1, 1, 12, 0), dto.getCreatedOn());
		assertEquals(LocalDateTime.of(2024, 2, 1, 12, 0), dto.getUpdatedOn());
	}

	@Test
	void testToUsers() {
		UsersDTO dto = new UsersDTO();
		dto.setId(2L);
		dto.setEmail("samayj04@gmail.com");
		dto.setHashedPassword("secure_hash");
		dto.setMobileNo("9876543210");
		dto.setName("Kalash Kondekar");
		dto.setRole("ADMIN");
		dto.setStatus(IsActiveStatus.INACTIVE);
		dto.setCreatedOn(LocalDateTime.of(2024, 3, 1, 12, 0));
		dto.setUpdatedOn(LocalDateTime.of(2024, 4, 1, 12, 0));

		Users user = mapper.toUsers(dto);

		assertNotNull(user);
		assertEquals(2L, user.getId());
		assertEquals("samayj04@gmail.com", user.getEmail());
		assertEquals("secure_hash", user.getHashedPassword());
		assertEquals("9876543210", user.getMobileNo());
		assertEquals("Kalash Kondekar", user.getName());
		assertEquals("ADMIN", user.getRole());
		assertEquals(IsActiveStatus.INACTIVE, user.getStatus());
		assertEquals(LocalDateTime.of(2024, 3, 1, 12, 0), user.getCreatedOn());
		assertEquals(LocalDateTime.of(2024, 4, 1, 12, 0), user.getUpdatedOn());
	}
}
