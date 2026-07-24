package com.kimwanyi.sacco.savings.service;

import com.kimwanyi.sacco.member.entity.Member;
import com.kimwanyi.sacco.savings.entity.SavingsTransaction;

import java.math.BigDecimal;
import java.util.List;

public interface SavingsService {
    Member findMemberForDeposit(String membershipNumber);

    Member findMemberForWithdrawal(String membershipNumber);

    Member findMemberForInternalTransfer(Member sender, String recipientMembershipNumber);

    BigDecimal getSavingsBalance(String membershipNumber);

    BigDecimal getSavingsBalance(Member member);

    List<SavingsTransaction> getRecentTransactions(Member member);

    long countCurrentMonthTransactions(Member member);

    void deposit(String membershipNumber, BigDecimal amount);

    void withdraw(String membershipNumber, BigDecimal amount);

    void transferToMember(Member sender, String recipientMembershipNumber, BigDecimal amount);
}
