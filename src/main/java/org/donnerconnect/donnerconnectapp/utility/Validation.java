package org.donnerconnect.donnerconnectapp.utility;

public class Validation {
    public boolean isValidEmail(String email) {

        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

        return email.matches(regex);
    }

    public boolean isStrongPassword(String password) {

        String regex =
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&#])[A-Za-z\\d@$!%*?#&]{8,}$";

        return password.matches(regex);
    }
}
