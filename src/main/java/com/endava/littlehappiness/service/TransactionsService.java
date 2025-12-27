package com.endava.littlehappiness.service;

import com.endava.littlehappiness.dtos.TransactionsDTO;
import com.endava.littlehappiness.entities.Transactions;

public interface TransactionsService {
	public TransactionsDTO addTransactions(Transactions transactions);
}
