package com.finpulse.repository;

import com.finpulse.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccountIdOrderByCreatedAtDesc(Long accountId);
    Page<Transaction> findByAccountIdOrderByCreatedAtDesc(Long accountId, Pageable pageable);

    @Query("SELECT t FROM Transaction t WHERE t.account.id = :accountId AND " +
           "(t.transactionType LIKE %:keyword% OR t.description LIKE %:keyword% OR " +
           "t.recipientName LIKE %:keyword% OR t.recipientAccount LIKE %:keyword%)")
    List<Transaction> searchTransactions(@Param("accountId") Long accountId, @Param("keyword") String keyword);

    @Query("SELECT t FROM Transaction t WHERE t.account.id = :accountId AND t.createdAt BETWEEN :start AND :end")
    List<Transaction> findTransactionsByDateRange(@Param("accountId") Long accountId,
                                                   @Param("start") LocalDateTime start,
                                                   @Param("end") LocalDateTime end);

    long count();
}