package com.finpulse.service.impl;

import com.finpulse.entity.Beneficiary;
import com.finpulse.entity.User;
import com.finpulse.exception.BadRequestException;
import com.finpulse.exception.ResourceNotFoundException;
import com.finpulse.repository.BeneficiaryRepository;
import com.finpulse.repository.UserRepository;
import com.finpulse.service.BeneficiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

    @Autowired
    private BeneficiaryRepository beneficiaryRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Beneficiary addBeneficiary(Long userId, String beneficiaryName, String accountNumber, String bankName, String nickname) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (beneficiaryRepository.existsByUserIdAndAccountNumber(userId, accountNumber)) {
            throw new BadRequestException("Beneficiary with this account number already exists");
        }

        Beneficiary beneficiary = Beneficiary.builder()
                .beneficiaryName(beneficiaryName)
                .accountNumber(accountNumber)
                .bankName(bankName != null ? bankName : "FinPulse Bank")
                .nickname(nickname)
                .isActive(true)
                .user(user)
                .build();

        return beneficiaryRepository.save(beneficiary);
    }

    @Override
    public List<Beneficiary> getUserBeneficiaries(Long userId) {
        return beneficiaryRepository.findByUserIdOrderByBeneficiaryNameAsc(userId);
    }

    @Override
    public void removeBeneficiary(Long beneficiaryId) {
        Beneficiary beneficiary = beneficiaryRepository.findById(beneficiaryId)
                .orElseThrow(() -> new ResourceNotFoundException("Beneficiary not found"));
        beneficiaryRepository.delete(beneficiary);
    }

    @Override
    public Beneficiary getBeneficiaryById(Long id) {
        return beneficiaryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Beneficiary not found with id: " + id));
    }
}