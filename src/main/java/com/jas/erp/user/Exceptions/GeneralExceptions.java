package com.jas.erp.user.Exceptions;

import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;

@Data
public class GeneralExceptions extends RuntimeException {

    private final HttpStatus status;
    private final String message;
    private final LocalDate time;

    public GeneralExceptions(HttpStatus status, String message, LocalDate time) {
        this.status = status;
        this.message = message;
        this.time = time;
    }

}
