package com.project.moneyTracker.modules.auth.infrastructure.web;

import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.RegisterUserPort;
import com.project.moneyTracker.modules.auth.domain.exceptions.UserAlreadyExistsException;
import com.project.moneyTracker.modules.auth.infrastructure.web.mapper.UserRegisterMapper;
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
@Getter
@Setter
@RequiredArgsConstructor
public class RegisterBean implements Serializable {

    private final RegisterUserPort registerUserPort;
    private final UserRegisterMapper userRegisterMapper;

    private String fullName;
    private String email;
    private String password;
    private String mainCurrency = "ARS";

    public void register() {//TODO debe ser string cuando las pantallas de inicio ya esten
        try {

            RegisterUserDTO registerUserDTO = userRegisterMapper.toDto(this);

            registerUserPort.register(registerUserDTO);

            showGrowl(FacesMessage.SEVERITY_INFO, "Éxito", "Cuenta creada para " + email);
            clean();

        } catch (UserAlreadyExistsException e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error de registro", e.getMessage()));
            //return null; // Nos quedamos en la página para que corrija el email

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_FATAL, "Error interno", "Ocurrió un error inesperado. Intente más tarde."));
            //return null;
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
