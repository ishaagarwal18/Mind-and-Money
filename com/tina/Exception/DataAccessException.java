package com.tina.Exception;

public class DataAccessException extends Exception {
    public DataAccessException(String message,Throwable caught) {
        super(message);
    }
}
