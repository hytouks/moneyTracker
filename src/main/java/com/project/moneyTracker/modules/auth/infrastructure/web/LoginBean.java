package com.project.moneyTracker.modules.auth.infrastructure.web;

import com.project.moneyTracker.modules.auth.application.port.in.LoginUserPort;
import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.dto.UserDTO;
import com.project.moneyTracker.modules.auth.infrastructure.web.mapper.UserLoginMapper;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.Optional;

@Component
@ViewScoped
@Getter
@Setter
@RequiredArgsConstructor
public class LoginBean implements Serializable {

    private final LoginUserPort loginUserPort;
    private final UserLoginMapper userLoginMapper;
    private final UserSessionBean userSessionBean;

    private String email;
    private String password;

    public void login() { // TODO cuando haya pagina a la que redireccionar cambiar esto a un String

        Optional<UserDTO> userDTO = loginUserPort.authenticate(email, password);

        if (userDTO.isPresent()) {
            userSessionBean.login(userDTO.get().getId(),userDTO.get().getEmail(),userDTO.get().getFullName());
            //return "dashboard.xhtml?faces-redirect=true"; TODO crear pagina a la que va a redireccionar el login
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Credenciales inválidas"));
            //return null;
        }
    }
}
