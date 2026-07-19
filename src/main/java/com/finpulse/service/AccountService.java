package com.finpulse.service;

import com.finpulse.entity.Account;

import java.util.List;

public interface AccountService {
    Account createAccount(Long userId, String accountType);
    Account findByAccountNumber(String accountNumber);
    List<Account> getUserAccounts(Long userId);
    Account getAccountById(Long id);
    void toggleAccountStatus(Long accountId);
    long countAccounts();
    long countActiveAccounts();
}