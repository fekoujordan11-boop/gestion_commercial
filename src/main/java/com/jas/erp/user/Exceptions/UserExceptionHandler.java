package com.jas.erp.user.Exceptions;
//TODO cette classe permet de customiser l'erreur renvoyée par le serveur
//tree

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.ZoneId;
import java.time.ZonedDateTime;
//four
@ControllerAdvice
public class UserExceptionHandler {

    @ExceptionHandler(value = {UserRequestException.class})
    public ResponseEntity<Object> handleException(UserRequestException e){
        //TODO create payload containing exceptions details
         UsersExceptions apiExceptions = new UsersExceptions(
                e.getMessage(),
                HttpStatus.BAD_REQUEST,
                ZonedDateTime.now(ZoneId.of("Z"))
        );
        //TODO return response
        return new ResponseEntity<>(apiExceptions,HttpStatus.BAD_REQUEST);
    }
}
