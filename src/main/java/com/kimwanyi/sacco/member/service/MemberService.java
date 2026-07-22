package com.kimwanyi.sacco.member.service;

import com.kimwanyi.sacco.member.entity.Member;

import java.util.List;

public interface MemberService {
    void registerMember(Member member);

    void updateMember(Member member);

    void activateMember(Member member);

    void deactivateMember(Member member);

    void deleteMember(Member member);

    Member findById(Long id);

    Member findByMembershipNumber(String membershipNumber);

    Member login(String membershipNumber, String password);

    List<Member> getAllMembers();
}
