package com.tina.Exception;

public class PasswordMismatchException extends ValidationException {
    public PasswordMismatchException(String message) {
        super(message);
    }
}
