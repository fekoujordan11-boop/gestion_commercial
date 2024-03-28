package com.jas.erp.user.Exceptions;

public class UnAuthorizedRequestExceptions extends RuntimeException {
    public UnAuthorizedRequestExceptions(String message) {
        super(message);
    }
}
