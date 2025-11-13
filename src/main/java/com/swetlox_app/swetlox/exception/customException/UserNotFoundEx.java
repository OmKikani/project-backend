package com.swetlox_app.swetlox.exception.customException;

public class UserNotFoundEx extends RuntimeException {
    public UserNotFoundEx(String message) {
        super(message);
    }
    
    public UserNotFoundEx(String message, Throwable cause) {
        super(message, cause);
    }
}
