package com.kimwanyi.sacco.admin.controller;

import com.kimwanyi.sacco.admin.entity.Admin;
import com.kimwanyi.sacco.admin.service.AdminService;
import com.kimwanyi.sacco.admin.service.AdminServiceImpl;
import com.kimwanyi.sacco.common.exception.BusinessException;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.io.Serializable;

@Named("adminBean")
@SessionScoped
public class AdminBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private AdminServiceImpl adminService;

    private String email;
    private String password;
    private Admin loggedInAdmin;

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

    private void addMessage(FacesMessage.Severity severity, String message) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, message, null));
    }
}
