package org.donnerconnect.donnerconnectapp.exceptions;

public class UserAlreadyExistsException extends RuntimeException {
    String message;

    public UserAlreadyExistsException(String message) {
        this.message = message;
    }
}