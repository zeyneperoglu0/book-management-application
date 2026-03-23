package com.tpe.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

@ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,String>> resourceNotFOundExceptionHandler(Exception ex){
    Map<String,String> map = new HashMap<>();
    map.put("message: ", ex.getMessage());
    map.put("status: ", "false");
    return new ResponseEntity<>(map, HttpStatus.NOT_FOUND);
}

@ExceptionHandler(ConflictException.class)
    public ResponseEntity<Map<String,String>>conflictExceptionHandler(Exception ex){
    Map<String,String> map = new HashMap<>();
    map.put("message: ", ex.getMessage());
    map.put("status: ", "false");
    return new ResponseEntity<>(map, HttpStatus.CONFLICT);
}











}
