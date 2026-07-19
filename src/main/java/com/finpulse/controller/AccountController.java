package com.finpulse.controller;

import com.finpulse.entity.Account;
import com.finpulse.entity.User;
import com.finpulse.security.CustomUserDetails;
import com.finpulse.service.AccountService;
import com.finpulse.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private NotificationService notificationService;

    @GetMapping
    public String viewAccounts(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        List<Account> accounts = accountService.getUserAccounts(user.getId());
        model.addAttribute("accounts", accounts);
        model.addAttribute("user", user);
        return "accounts";
    }

    @PostMapping("/create")
    public String createAccount(@AuthenticationPrincipal CustomUserDetails userDetails,
                                @RequestParam String accountType,
                                RedirectAttributes redirectAttributes) {
        try {
            User user = userDetails.getUser();
            Account account = accountService.createAccount(user.getId(), accountType);
            notificationService.createNotification(user.getId(),
                    "Your " + accountType + " account (" + account.getAccountNumber() + ") has been created successfully!",
                    "SUCCESS");
            redirectAttributes.addFlashAttribute("success", "Account created successfully! Account Number: " + account.getAccountNumber());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/accounts";
    }
}