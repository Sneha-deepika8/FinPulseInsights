package com.finpulse.service.impl;

import com.finpulse.entity.Account;
import com.finpulse.entity.User;
import com.finpulse.exception.ResourceNotFoundException;
import com.finpulse.repository.AccountRepository;
import com.finpulse.repository.UserRepository;
import com.finpulse.service.AccountService;
import com.finpulse.util.AccountNumberGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountNumberGenerator accountNumberGenerator;

    @Override
    public Account createAccount(Long userId, String accountType) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String accountNumber;
        do {
            accountNumber = accountNumberGenerator.generateAccountNumber();
        } while (accountRepository.existsByAccountNumber(accountNumber));

        Account account = Account.builder()
                .accountNumber(accountNumber)
                .accountType(accountType.toUpperCase())
                .balance(BigDecimal.ZERO)
                .isActive(true)
                .user(user)
                .build();

        return accountRepository.save(account);
    }

    @Override
    public Account findByAccountNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with number: " + accountNumber));
    }

    @Override
    public List<Account> getUserAccounts(Long userId) {
        return accountRepository.findByUserId(userId);
    }

    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
    }

    @Override
    public void toggleAccountStatus(Long accountId) {
        Account account = getAccountById(accountId);
        account.setActive(!account.isActive());
        accountRepository.save(account);
    }

    @Override
    public long countAccounts() {
        return accountRepository.count();
    }

    @Override
    public long countActiveAccounts() {
        return accountRepository.countByIsActiveTrue();
    }
}