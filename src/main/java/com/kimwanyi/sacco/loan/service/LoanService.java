package com.kimwanyi.sacco.loan.service;

import com.kimwanyi.sacco.loan.entity.Loan;
import com.kimwanyi.sacco.loan.entity.LoanApplication;
import com.kimwanyi.sacco.member.entity.Member;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface LoanService {
    LoanApplication submitLoanApplication(Member member, BigDecimal requestedAmount, String purpose, Integer repaymentPeriod);

    Optional<Loan> findApprovedLoanByMember(Member member);

    List<Loan> getApprovedLoans();

    List<LoanApplication> getPendingLoanApplications();

    void approveLoanApplication(LoanApplication application);

    void rejectLoanApplication(LoanApplication application);
}
