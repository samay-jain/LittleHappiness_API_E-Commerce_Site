package com.endava.littlehappiness.mapper;

import org.springframework.stereotype.Component;

import com.endava.littlehappiness.dtos.TransactionsDTO;
import com.endava.littlehappiness.entities.Transactions;

@Component
public class TransactionsMapper {
	public TransactionsDTO toTransactionsDTO(Transactions transactions) {
		TransactionsDTO dto = new TransactionsDTO();
		dto.setTransactionId(transactions.getTransactionId());
		dto.setAmount(transactions.getAmount());
		dto.setDateTime(transactions.getDateTime());
		dto.setId(transactions.getId());
		dto.setModeOfPayment(transactions.getModeOfPayment());
		dto.setTransactionType(transactions.getTransactionType());
		return dto;
	}

	public Transactions toTransactions(TransactionsDTO dto) {
		Transactions transactions = new Transactions();
		transactions.setTransactionId(dto.getTransactionId());
		transactions.setAmount(dto.getAmount());
		transactions.setDateTime(dto.getDateTime());
		transactions.setId(dto.getId());
		transactions.setModeOfPayment(dto.getModeOfPayment());
		transactions.setTransactionType(dto.getTransactionType());
		return transactions;
	}
}
