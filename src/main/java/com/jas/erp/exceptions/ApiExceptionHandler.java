package com.jas.erp.exceptions;
//TODO cette classe permet de customiser l'erreur renvoyée par le serveur

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.ZoneId;
import java.time.ZonedDateTime;

@ControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(value = {ApiRequestException.class})
    public ResponseEntity<Object> handleException(ApiRequestException e){
        //TODO create payload containing exceptions details
         ApiExceptions apiExceptions = new ApiExceptions(
                e.getMessage(),
                HttpStatus.BAD_REQUEST,
                ZonedDateTime.now(ZoneId.of("Z"))
        );
        //TODO return response
        return new ResponseEntity<>(apiExceptions,HttpStatus.BAD_REQUEST);
    }
}
