package com.tina.Exception;

public class UsernameAlreadyExistsException extends ValidationException {
    public UsernameAlreadyExistsException(String message) {
        super(message);
    }
}
