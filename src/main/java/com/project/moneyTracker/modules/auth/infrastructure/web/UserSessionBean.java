package com.project.moneyTracker.modules.auth.infrastructure.web;

import lombok.Data;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.io.Serializable;

@Component
@SessionScope
@Data
public class UserSessionBean implements Serializable {

    private Long userId;
    private String email;
    private String fullName;
    private boolean loggedIn = false;

    public void login(Long id, String email, String fullName) {
        this.userId = id;
        this.email = email;
        this.fullName = fullName;
        this.loggedIn = true;
    }

    public String logout() {
        this.userId = null;
        this.email = null;
        this.fullName = null;
        this.loggedIn = false;
        return "/login.xhtml?faces-redirect=true";
    }
}
