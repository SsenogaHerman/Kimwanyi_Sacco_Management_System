package com.kimwanyi.sacco.loan.dao;

import com.kimwanyi.sacco.loan.entity.Loan;
import com.kimwanyi.sacco.member.entity.Member;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public interface LoanDAO {
    Optional<Loan> findApprovedLoanByMember(Member member);

    Optional<Loan> findApprovedLoanByMember(Member member, Session session);

    Optional<Loan> findActiveLoanByMember(Member member);

    List<Loan> findApprovedLoans();

    void save(Loan loan, Session session);

    void update(Loan loan, Session session);
}
