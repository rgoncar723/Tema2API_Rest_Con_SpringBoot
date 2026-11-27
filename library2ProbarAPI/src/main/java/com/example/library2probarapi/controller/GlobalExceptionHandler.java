package com.example.library2probarapi.controller;

import com.example.library2probarapi.exception.BookNotFoundedException;
import com.example.library2probarapi.exception.DuplicateTittleExeption;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BookNotFoundedException.class)
    public ProblemDetail handleBookBotFound(BookNotFoundedException ex){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problemDetail.setTitle("Libro no encontrado...");
        return problemDetail;
    }
    /*@ExceptionHandler(DuplicateTittleExeption.class)
     public ProblemDetail handleDuplicateEmail(DuplicateTittleExeption ex){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problemDetail.setTitle("Titulo duplicado");
        return problemDetail;
    }
     */

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidationErrors(
            MethodArgumentNotValidException ex) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos...");

        problem.setTitle("Error de validación");

        Map<String, String> errors = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(
                e -> errors.merge(
                        e.getField(),
                        e.getDefaultMessage(),
                        (oldV, newV)-> String.format("%s -> %s\n",oldV,newV)));
        return  problem;
    }
}
