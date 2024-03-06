package com.jas.erp.user.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.ZoneId;
import java.time.ZonedDateTime;
//one
@ControllerAdvice
public class NotFoundExceptions {
    @ExceptionHandler(value = {NotFoundRequestExceptions.class})
    public ResponseEntity<Object> handleException(NotFoundRequestExceptions e){
        //TODO create payload containing exceptions details
        UsersExceptions usersExceptions = new UsersExceptions(
                e.getMessage(),
                HttpStatus.NOT_FOUND,
                ZonedDateTime.now(ZoneId.of("Z"))
        );
        //TODO return response
        return new ResponseEntity<>(usersExceptions,HttpStatus.NOT_FOUND);
    }
}
