package org.donnerconnect.donnerconnectapp.exceptions;

public class WeakPasswordException extends RuntimeException{
    String message;
    public WeakPasswordException(String message){
       this.message=message;

    }

}
