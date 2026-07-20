package com.kimwanyi.sacco.member.controller;


import com.kimwanyi.sacco.member.entity.Member;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import javax.faces.bean.ManagedBean;
import java.io.Serializable;








@Named(value = "memberBean")
@SessionScoped

public class MemberBean implements Serializable {


    private Member member;


@Inject
    public MemberBean() {
        member = new Member();

    }
}
