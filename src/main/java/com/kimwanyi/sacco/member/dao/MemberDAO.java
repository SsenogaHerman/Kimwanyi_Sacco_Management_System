package com.kimwanyi.sacco.member.dao;

import com.kimwanyi.sacco.member.entity.Member;

import java.util.List;

public interface MemberDAO {
    void save(Member member);

    void update(Member member);

    void delete(Member member);

    Member findById(Long id);

    Member findByMembershipNumber(String membershipNumber);

    List<Member> findAll();
}
