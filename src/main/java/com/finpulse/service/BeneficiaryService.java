package com.finpulse.service;

import com.finpulse.entity.Beneficiary;

import java.util.List;

public interface BeneficiaryService {
    Beneficiary addBeneficiary(Long userId, String beneficiaryName, String accountNumber, String bankName, String nickname);
    List<Beneficiary> getUserBeneficiaries(Long userId);
    void removeBeneficiary(Long beneficiaryId);
    Beneficiary getBeneficiaryById(Long id);
}