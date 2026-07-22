package com.kimwanyi.sacco.member.dao;

import com.kimwanyi.sacco.member.entity.Member;
import org.hibernate.Session;

import java.util.List;

public interface MemberDAO {
    void save(Member member);

    void update(Member member);

    void updateMemberStatus(Member member);

    void delete(Member member);

    Member findById(Long id);

    Member findByMembershipNumber(String membershipNumber);

    Member login(String membershipNumber, String password);

    Member findByEmail(String email);

    Member findByEmail(String email, Session session);

    void save(Member member, Session session);

    void update(Member member, Session session);

    List<Member> findAll();
}
