package com.finpulse.controller;

import com.finpulse.dto.RegisterRequest;
import com.finpulse.entity.*;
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
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private AuditLogService auditLogService;
    
    @Autowired
    private BeneficiaryService beneficiaryService;


    @Autowired
    private NotificationService notificationService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("totalUsers", userService.countUsers());
        model.addAttribute("totalCustomers", userService.countCustomers());
        model.addAttribute("totalEmployees", userService.countEmployees());
        model.addAttribute("totalAccounts", accountService.countAccounts());
        model.addAttribute("totalTransactions", transactionService.countTransactions());

        // Required by admin-dashboard.html
        model.addAttribute("registerRequest", new RegisterRequest());
        model.addAttribute("users", userService.findAllUsers());

        return "admin-dashboard";
  
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", userService.findAllUsers());
        return "users";
    }

    @GetMapping("/customers")
    public String viewCustomers(Model model) {
        model.addAttribute("customers", userService.findAllCustomers());
        return "admin-dashboard";
    }

    @GetMapping("/employees")
    public String viewEmployees(Model model) {
        model.addAttribute("employees", userService.findAllEmployees());
        return "admin-dashboard";
    }

    @GetMapping("/add-employee")
    public String showAddEmployeeForm(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "admin-dashboard";
    }

    @PostMapping("/add-employee")
    public String addEmployee(@Valid @ModelAttribute("registerRequest") RegisterRequest request,
                              BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "admin-dashboard";
        }
        try {
            userService.addEmployee(request);
            redirectAttributes.addFlashAttribute("success", "Employee added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/toggle-user/{userId}")
    public String toggleUserStatus(@PathVariable Long userId, RedirectAttributes redirectAttributes) {
        try {
            userService.toggleUserStatus(userId);
            redirectAttributes.addFlashAttribute("success", "User status updated!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/transactions")
    public String viewAllTransactions(Model model) {
        model.addAttribute("transactions", List.of());
        return "transactions";
    }

    @GetMapping("/audit-logs")
    public String viewAuditLogs(Model model) {
        model.addAttribute("logs", auditLogService.getAllLogs());
        return "admin-dashboard";
    }

    @GetMapping("/accounts")
    public String manageAccounts(Model model) {
        model.addAttribute("accounts", List.of());
        return "admin-dashboard";
    }
    
    
   
}