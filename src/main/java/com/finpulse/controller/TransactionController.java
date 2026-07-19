package com.finpulse.controller;

import com.finpulse.dto.DepositRequest;
import com.finpulse.dto.TransferRequest;
import com.finpulse.dto.WithdrawRequest;
import com.finpulse.entity.Account;
import com.finpulse.entity.Transaction;
import com.finpulse.security.CustomUserDetails;
import com.finpulse.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private NotificationService notificationService;

    @Autowired
    private BeneficiaryService beneficiaryService;

    @GetMapping
    public String viewTransactions(@AuthenticationPrincipal CustomUserDetails userDetails,
                                   @RequestParam(required = false) Long accountId,
                                   @RequestParam(required = false) String keyword,
                                   Model model) {
        if (accountId == null) {
            List<Account> accounts = accountService.getUserAccounts(userDetails.getUser().getId());
            if (!accounts.isEmpty()) {
                accountId = accounts.get(0).getId();
            }
        }

        if (accountId != null) {
            List<Transaction> transactions;
            if (keyword != null && !keyword.isEmpty()) {
                transactions = transactionService.searchTransactions(accountId, keyword);
                model.addAttribute("keyword", keyword);
            } else {
                transactions = transactionService.getAccountTransactions(accountId);
            }
            model.addAttribute("transactions", transactions);
            model.addAttribute("selectedAccountId", accountId);
        }

        model.addAttribute("accounts", accountService.getUserAccounts(userDetails.getUser().getId()));
        model.addAttribute("depositRequest", new DepositRequest());
        model.addAttribute("withdrawRequest", new WithdrawRequest());
        model.addAttribute("transferRequest", new TransferRequest());

        return "transactions";
    }

    @PostMapping("/deposit")
    public String deposit(@AuthenticationPrincipal CustomUserDetails userDetails,
                          @RequestParam Long accountId,
                          @Valid @ModelAttribute("depositRequest") DepositRequest request,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "redirect:/transactions";
        }
        try {
            Transaction transaction = transactionService.deposit(accountId, request);
            notificationService.createNotification(userDetails.getUser().getId(),
                    "₹" + request.getAmount() + " deposited successfully. New balance: ₹" + transaction.getBalanceAfter(),
                    "SUCCESS");
            redirectAttributes.addFlashAttribute("success", "Deposit successful!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/transactions";
    }

    @PostMapping("/withdraw")
    public String withdraw(@AuthenticationPrincipal CustomUserDetails userDetails,
                           @RequestParam Long accountId,
                           @Valid @ModelAttribute("withdrawRequest") WithdrawRequest request,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "redirect:/transactions";
        }
        try {
            Transaction transaction = transactionService.withdraw(accountId, request);
            notificationService.createNotification(userDetails.getUser().getId(),
                    "₹" + request.getAmount() + " withdrawn successfully. New balance: ₹" + transaction.getBalanceAfter(),
                    "SUCCESS");
            redirectAttributes.addFlashAttribute("success", "Withdrawal successful!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/transactions";
    }

    @PostMapping("/transfer")
    public String transfer(@AuthenticationPrincipal CustomUserDetails userDetails,
                           @RequestParam Long fromAccountId,
                           @Valid @ModelAttribute("transferRequest") TransferRequest request,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "redirect:/transactions";
        }
        try {
            Transaction transaction = transactionService.transfer(fromAccountId, request);
            notificationService.createNotification(userDetails.getUser().getId(),
                    "₹" + request.getAmount() + " transferred to " + request.getRecipientName() + " successfully.",
                    "SUCCESS");
            redirectAttributes.addFlashAttribute("success", "Transfer successful!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/transactions";
    }
}