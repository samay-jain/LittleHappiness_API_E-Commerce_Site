package com.endava.littlehappiness.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.endava.littlehappiness.dtos.TransactionsDTO;
import com.endava.littlehappiness.entities.Transactions;

class TransactionsMapperTest {

	private TransactionsMapper mapper;

	@BeforeEach
	void setUp() {
		mapper = new TransactionsMapper();
	}

	@Test
	void testToTransactionsDTO() {
		Transactions transactions = new Transactions();
		transactions.setId(1L);
		transactions.setTransactionId("TXN12345");
		transactions.setAmount(499.99);
		transactions.setDateTime(LocalDateTime.now());
		transactions.setModeOfPayment("Credit Card");
		transactions.setTransactionType("Purchase");

		TransactionsDTO dto = mapper.toTransactionsDTO(transactions);

		assertNotNull(dto);
		assertEquals(1L, dto.getId());
		assertEquals("TXN12345", dto.getTransactionId());
		assertEquals(499.99, dto.getAmount());
		assertNotNull(dto.getDateTime());
		assertEquals("Credit Card", dto.getModeOfPayment());
		assertEquals("Purchase", dto.getTransactionType());
	}

	@Test
	void testToTransactions() {
		TransactionsDTO dto = new TransactionsDTO();
		dto.setId(2L);
		dto.setTransactionId("TXN67890");
		dto.setAmount(299.99);
		dto.setDateTime(LocalDateTime.now());
		dto.setModeOfPayment("Debit Card");
		dto.setTransactionType("Refund");

		Transactions transactions = mapper.toTransactions(dto);
		assertNotNull(transactions);
		assertEquals(2L, transactions.getId());
		assertEquals("TXN67890", transactions.getTransactionId());
		assertEquals(299.99, transactions.getAmount());
		assertNotNull(transactions.getDateTime());
		assertEquals("Debit Card", transactions.getModeOfPayment());
		assertEquals("Refund", transactions.getTransactionType());
	}
}
