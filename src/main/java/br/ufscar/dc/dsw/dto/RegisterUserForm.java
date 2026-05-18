package br.ufscar.dc.dsw.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterUserForm {

    @NotBlank(message = "{registerUserForm.username.notblank}")
    @Size(min = 3, max = 40, message = "{registerUserForm.username.size}")
    private String username;

    @NotBlank(message = "{registerUserForm.password.notblank}")
    @Size(min = 3, max = 60, message = "{registerUserForm.password.size}")
    private String password;

    @NotBlank(message = "{registerUserForm.confirmPassword.notblank}")
    private String confirmPassword;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    @Override
    public String toString() {
        return "RegisterUserForm{" +
                "username='" + username + '\'' +
                '}';
    }
}
