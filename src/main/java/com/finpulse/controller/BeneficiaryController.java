package com.finpulse.controller;

import com.finpulse.entity.Beneficiary;
import com.finpulse.entity.User;
import com.finpulse.security.CustomUserDetails;
import com.finpulse.service.BeneficiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/beneficiaries")
public class BeneficiaryController {

    @Autowired
    private BeneficiaryService beneficiaryService;

    @GetMapping
    public String viewBeneficiaries(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {
        User user = userDetails.getUser();
        List<Beneficiary> beneficiaries = beneficiaryService.getUserBeneficiaries(user.getId());
        model.addAttribute("beneficiaries", beneficiaries);
        return "beneficiaries";
    }

    @PostMapping("/add")
    public String addBeneficiary(@AuthenticationPrincipal CustomUserDetails userDetails,
                                 @RequestParam String beneficiaryName,
                                 @RequestParam String accountNumber,
                                 @RequestParam(required = false) String bankName,
                                 @RequestParam(required = false) String nickname,
                                 RedirectAttributes redirectAttributes) {
        try {
            User user = userDetails.getUser();
            beneficiaryService.addBeneficiary(user.getId(), beneficiaryName, accountNumber, bankName, nickname);
            redirectAttributes.addFlashAttribute("success", "Beneficiary added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/beneficiaries";
    }

    @PostMapping("/remove/{id}")
    public String removeBeneficiary(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            beneficiaryService.removeBeneficiary(id);
            redirectAttributes.addFlashAttribute("success", "Beneficiary removed successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/beneficiaries";
    }
}