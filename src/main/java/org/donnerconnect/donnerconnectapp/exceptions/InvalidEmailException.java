package org.donnerconnect.donnerconnectapp.exceptions;

public class InvalidEmailException extends RuntimeException{
    String message;
    public InvalidEmailException(String message)
    {
        this.message=message;
    }
}
