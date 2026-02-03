package com.tina.Exception;

public class InvalidEmailFormatException extends ValidationException {
    public InvalidEmailFormatException(String message) {
        super(message);
    }
}
