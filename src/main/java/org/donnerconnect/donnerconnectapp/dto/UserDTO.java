package org.donnerconnect.donnerconnectapp.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.antlr.v4.runtime.misc.NotNull;
import org.donnerconnect.donnerconnectapp.entity.Donor;
import org.donnerconnect.donnerconnectapp.entity.Ngo;
import org.donnerconnect.donnerconnectapp.enums.Role;
import org.hibernate.annotations.processing.Pattern;

import java.time.LocalDateTime;

public class UserDTO {
        @NotBlank
        @Size(min = 3, max = 50)
        private String username;

        @Email
        @NotBlank
        private String email;

        @NotBlank
        @Size(min = 8, max = 20)
        private String password;


        private String phoneNumber;


        private Role role;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

}