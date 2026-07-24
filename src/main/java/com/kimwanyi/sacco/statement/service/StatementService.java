package com.kimwanyi.sacco.statement.service;

import com.kimwanyi.sacco.member.entity.Member;

public interface StatementService {
    byte[] generateMemberStatement(Member member);
}
