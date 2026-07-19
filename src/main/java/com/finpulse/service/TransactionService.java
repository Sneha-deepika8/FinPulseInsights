package com.finpulse.service;

import com.finpulse.dto.DepositRequest;
import com.finpulse.dto.TransferRequest;
import com.finpulse.dto.WithdrawRequest;
import com.finpulse.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TransactionService {
    Transaction deposit(Long accountId, DepositRequest request);
    Transaction withdraw(Long accountId, WithdrawRequest request);
    Transaction transfer(Long fromAccountId, TransferRequest request);
    List<Transaction> getAccountTransactions(Long accountId);
    Page<Transaction> getAccountTransactionsPaginated(Long accountId, Pageable pageable);
    List<Transaction> searchTransactions(Long accountId, String keyword);
    Transaction getTransactionById(Long id);
    long countTransactions();
}