package com.kimwanyi.sacco.admin.controller;

import com.kimwanyi.sacco.admin.entity.Admin;
import com.kimwanyi.sacco.admin.service.AdminService;
import com.kimwanyi.sacco.common.exception.BusinessException;
import com.kimwanyi.sacco.member.entity.MembershipApplication;
import com.kimwanyi.sacco.member.service.MembershipApplicationService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.List;

@Named("adminBean")
@SessionScoped
public class AdminBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private AdminService adminService;

    @Inject
    private MembershipApplicationService membershipApplicationService;

    private String email;
    private String password;
    private Admin loggedInAdmin;
    private List<MembershipApplication> pendingApplications;

    public String login() {
        try {
            loggedInAdmin = adminService.login(email, password);
            password = null;
            return "/pages/admin/dashboard.xhtml?faces-redirect=true";
        } catch (BusinessException ex) {
            addMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage());
            return null;
        }
    }

    public String logout() {
        loggedInAdmin = null;
        email = null;
        password = null;
        return "/pages/admin/login.xhtml?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return loggedInAdmin != null;
    }

    public void loadPendingApplications() {
        pendingApplications = membershipApplicationService.getPendingApplications();
    }

    public void approveApplication(MembershipApplication application) {
        try {
            membershipApplicationService.approveApplication(application);
            loadPendingApplications();
            addMessage(FacesMessage.SEVERITY_INFO, "Application approved successfully.");
        } catch (BusinessException ex) {
            addMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage());
        }
    }

    public void rejectApplication(MembershipApplication application) {
        try {
            membershipApplicationService.rejectApplication(application);
            loadPendingApplications();
            addMessage(FacesMessage.SEVERITY_INFO, "Application rejected successfully.");
        } catch (BusinessException ex) {
            addMessage(FacesMessage.SEVERITY_ERROR, ex.getMessage());
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Admin getLoggedInAdmin() {
        return loggedInAdmin;
    }

    public void setLoggedInAdmin(Admin loggedInAdmin) {
        this.loggedInAdmin = loggedInAdmin;
    }

    public List<MembershipApplication> getPendingApplications() {
        if (pendingApplications == null) {
            loadPendingApplications();
        }
        return pendingApplications;
    }

    public void setPendingApplications(List<MembershipApplication> pendingApplications) {
        this.pendingApplications = pendingApplications;
    }

    private void addMessage(FacesMessage.Severity severity, String message) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, message, null));
    }
}
