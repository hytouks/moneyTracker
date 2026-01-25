package com.project.moneyTracker.modules.auth.infrastructure.web;

import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.RegisterUserPort;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component("registerBean")
@ViewScoped
@RequiredArgsConstructor
public class RegisterBean implements Serializable {

    private final RegisterUserPort registerUserPort;

    @Getter
    @Setter
    private String fullName;
    @Getter
    @Setter
    private String email;
    @Getter
    @Setter
    private String password;
    @Getter
    @Setter
    private String mainCurrency = "ARS";

    public void register() {
        try {

            RegisterUserDTO registerUserDTO = RegisterUserDTO.builder()
                    .fullName(this.fullName)
                    .email(this.email)
                    .password(this.password)
                    .mainCurrency(this.mainCurrency)
                    .build();

            registerUserPort.register(registerUserDTO);

            showGrowl(FacesMessage.SEVERITY_INFO, "Éxito", "Cuenta creada para " + email);
            clean();

        } catch (Exception e) {
            showGrowl(FacesMessage.SEVERITY_ERROR, "Error de Registro", e.getMessage());
        }
    }

    private void showGrowl(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }

    private void clean() {
        this.fullName = null;
        this.email = null;
        this.password = null;
    }
}
