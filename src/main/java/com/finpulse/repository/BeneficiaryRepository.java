package com.finpulse.repository;

import com.finpulse.entity.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
    List<Beneficiary> findByUserIdOrderByBeneficiaryNameAsc(Long userId);
    List<Beneficiary> findByUserIdAndIsActiveTrue(Long userId);
    boolean existsByUserIdAndAccountNumber(Long userId, String accountNumber);
}