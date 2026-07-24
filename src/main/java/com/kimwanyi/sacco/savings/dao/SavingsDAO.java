package com.kimwanyi.sacco.savings.dao;

import com.kimwanyi.sacco.savings.entity.SavingsAccount;
import com.kimwanyi.sacco.savings.entity.SavingsTransaction;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SavingsDAO {
    void save(SavingsAccount savingsAccount, Session session);

    void save(SavingsTransaction savingsTransaction, Session session);

    Optional<SavingsAccount> findByMemberId(Long memberId, Session session);

    List<SavingsTransaction> findRecentTransactionsByMemberId(Long memberId, int maxResults, Session session);

    List<SavingsTransaction> findTransactionsByMemberId(Long memberId, Session session);

    long countTransactionsByMemberIdFromDate(Long memberId, LocalDate fromDate, Session session);

    void update(SavingsAccount savingsAccount, Session session);
}
