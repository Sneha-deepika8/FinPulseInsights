package com.finpulse.controller;

import com.finpulse.entity.*;
import com.finpulse.security.CustomUserDetails;
import com.finpulse.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private UserService userService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        long totalCustomers = userService.countCustomers();
        long totalAccounts = accountService.countActiveAccounts();

        model.addAttribute("user", user);
        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("totalAccounts", totalAccounts);

        return "employee-dashboard";
    }

    @GetMapping("/customers")
    public String viewCustomers(Model model) {
        model.addAttribute("customers", userService.findAllCustomers());
        return "employee-dashboard";
    }

    @GetMapping("/customers/search")
    public String searchCustomers(@RequestParam String keyword, Model model) {
        model.addAttribute("customers", userService.searchUsers(keyword));
        model.addAttribute("keyword", keyword);
        return "employee-dashboard";
    }

    @GetMapping("/verify-accounts")
    public String verifyAccounts(Model model) {
        model.addAttribute("accounts", List.of());
        return "employee-dashboard";
    }

    @PostMapping("/toggle-account/{accountId}")
    public String toggleAccount(@PathVariable Long accountId, RedirectAttributes redirectAttributes) {
        try {
            accountService.toggleAccountStatus(accountId);
            redirectAttributes.addFlashAttribute("success", "Account status updated!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/employee/dashboard";
    }

    @GetMapping("/transactions")
    public String viewTransactions(@RequestParam(required = false) Long accountId, Model model) {
        if (accountId != null) {
            model.addAttribute("transactions", transactionService.getAccountTransactions(accountId));
        }
        return "employee-dashboard";
    }
}