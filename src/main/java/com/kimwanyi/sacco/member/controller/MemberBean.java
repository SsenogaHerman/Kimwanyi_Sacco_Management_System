package com.kimwanyi.sacco.member.controller;

import com.kimwanyi.sacco.common.exception.BusinessException;
import com.kimwanyi.sacco.member.entity.Member;
import com.kimwanyi.sacco.member.service.MemberService;
import com.kimwanyi.sacco.member.service.MemberServiceImpl;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("memberBean")
@RequestScoped
public class MemberBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private MemberServiceImpl  memberService;

    private Member member = new Member();
    private List<Member> members;

    public void register() {
        try {
            memberService.registerMember(member);
            member = new Member();
            loadMembers();
            addMessage(FacesMessage.SEVERITY_INFO, "Member registered successfully.");
        } catch (BusinessException ex) {
            addMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage());
        }
    }

    public void update() {
        try {
            memberService.updateMember(member);
            member = new Member();
            loadMembers();
            addMessage(FacesMessage.SEVERITY_INFO, "Member updated successfully.");
        } catch (BusinessException ex) {
            addMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage());
        }
    }

    public void delete() {
        try {
            memberService.deleteMember(member);
            member = new Member();
            loadMembers();
            addMessage(FacesMessage.SEVERITY_INFO, "Member deleted successfully.");
        } catch (BusinessException ex) {
            addMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage());
        }
    }

    public void loadMembers() {
        members = memberService.getAllMembers();
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public List<Member> getMembers() {
        if (members == null) {
            loadMembers();
        }
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    private void addMessage(FacesMessage.Severity severity, String message) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, message, null));
    }
}
