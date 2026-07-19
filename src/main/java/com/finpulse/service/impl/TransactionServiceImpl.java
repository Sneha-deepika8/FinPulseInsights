package com.finpulse.service.impl;

import com.finpulse.dto.DepositRequest;
import com.finpulse.dto.TransferRequest;
import com.finpulse.dto.WithdrawRequest;
import com.finpulse.entity.Account;
import com.finpulse.entity.Transaction;
import com.finpulse.exception.BadRequestException;
import com.finpulse.exception.InsufficientBalanceException;
import com.finpulse.exception.ResourceNotFoundException;
import com.finpulse.repository.AccountRepository;
import com.finpulse.repository.TransactionRepository;
import com.finpulse.service.TransactionService;
import com.finpulse.util.TransactionIdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionIdGenerator transactionIdGenerator;

    @Override
    @Transactional
    public Transaction deposit(Long accountId, DepositRequest request) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        if (!account.isActive()) {
            throw new BadRequestException("Account is inactive");
        }

        BigDecimal balanceBefore = account.getBalance();
        account.setBalance(balanceBefore.add(request.getAmount()));
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .transactionId(transactionIdGenerator.generateTransactionId())
                .transactionType("DEPOSIT")
                .amount(request.getAmount())
                .balanceBefore(balanceBefore)
                .balanceAfter(account.getBalance())
                .description(request.getDescription() != null ? request.getDescription() : "Cash deposit")
                .status("COMPLETED")
                .account(account)
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional
    public Transaction withdraw(Long accountId, WithdrawRequest request) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        if (!account.isActive()) {
            throw new BadRequestException("Account is inactive");
        }

        if (account.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        BigDecimal balanceBefore = account.getBalance();
        account.setBalance(balanceBefore.subtract(request.getAmount()));
        accountRepository.save(account);

        Transaction transaction = Transaction.builder()
                .transactionId(transactionIdGenerator.generateTransactionId())
                .transactionType("WITHDRAWAL")
                .amount(request.getAmount())
                .balanceBefore(balanceBefore)
                .balanceAfter(account.getBalance())
                .description(request.getDescription() != null ? request.getDescription() : "Cash withdrawal")
                .status("COMPLETED")
                .account(account)
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @Transactional
    public Transaction transfer(Long fromAccountId, TransferRequest request) {
        Account fromAccount = accountRepository.findById(fromAccountId)
                .orElseThrow(() -> new ResourceNotFoundException("Source account not found"));

        Account toAccount = accountRepository.findByAccountNumber(request.getRecipientAccount())
                .orElseThrow(() -> new ResourceNotFoundException("Recipient account not found"));

        if (!fromAccount.isActive() || !toAccount.isActive()) {
            throw new BadRequestException("One or both accounts are inactive");
        }

        if (fromAccount.getId().equals(toAccount.getId())) {
            throw new BadRequestException("Cannot transfer to the same account");
        }

        if (fromAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        BigDecimal senderBalanceBefore = fromAccount.getBalance();
        fromAccount.setBalance(senderBalanceBefore.subtract(request.getAmount()));
        accountRepository.save(fromAccount);

        BigDecimal recipientBalanceBefore = toAccount.getBalance();
        toAccount.setBalance(recipientBalanceBefore.add(request.getAmount()));
        accountRepository.save(toAccount);

        Transaction transaction = Transaction.builder()
                .transactionId(transactionIdGenerator.generateTransactionId())
                .transactionType("TRANSFER")
                .amount(request.getAmount())
                .balanceBefore(senderBalanceBefore)
                .balanceAfter(fromAccount.getBalance())
                .description(request.getDescription() != null ? request.getDescription() : "Fund transfer")
                .status("COMPLETED")
                .recipientAccount(request.getRecipientAccount())
                .recipientName(request.getRecipientName())
                .account(fromAccount)
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getAccountTransactions(Long accountId) {
        return transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId);
    }

    @Override
    public Page<Transaction> getAccountTransactionsPaginated(Long accountId, Pageable pageable) {
        return transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId, pageable);
    }

    @Override
    public List<Transaction> searchTransactions(Long accountId, String keyword) {
        return transactionRepository.searchTransactions(accountId, keyword);
    }

    @Override
    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + id));
    }

    @Override
    public long countTransactions() {
        return transactionRepository.count();
    }
}