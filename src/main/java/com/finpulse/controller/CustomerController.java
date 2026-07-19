package com.finpulse.controller;

import com.finpulse.entity.*;
import com.finpulse.security.CustomUserDetails;
import com.finpulse.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private BeneficiaryService beneficiaryService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        List<Account> accounts = accountService.getUserAccounts(user.getId());
        long unreadCount = notificationService.getUnreadCount(user.getId());

        model.addAttribute("user", user);
        model.addAttribute("accounts", accounts);
        model.addAttribute("unreadCount", unreadCount);

        if (!accounts.isEmpty()) {
            Account primaryAccount = accounts.get(0);
            model.addAttribute("primaryAccount", primaryAccount);
            List<Transaction> recentTransactions = transactionService.getAccountTransactions(primaryAccount.getId());
            model.addAttribute("recentTransactions",
                    recentTransactions.size() > 5 ? recentTransactions.subList(0, 5) : recentTransactions);
        }

        return "customer-dashboard";
    }
}