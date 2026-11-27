package com.example.library2proyectofinaldeltema.controller;

import com.example.library2proyectofinaldeltema.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {

        @ExceptionHandler({
                BookAlreadyLoanException.class,
                LoanAlreadyReturnedException.class,
                MemberNotActiveException.class
        })
        public ProblemDetail handleNotFound(RuntimeException ex) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
            problem.setTitle("Conflicto");
            return problem;
        }

        @ExceptionHandler(LoanNotFoundException.class)
        public ProblemDetail handleNotFound(LoanNotFoundException ex) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
            problem.setTitle("Préstamo no encontrado...");
            return problem;
        }


        @ExceptionHandler(DuplicateEmailException.class)
        public ProblemDetail handleDuplicateEmail(DuplicateEmailException ex) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
            problem.setTitle("Email duplicado...");
            return problem;
        }


        @ExceptionHandler(BookNotFoundException.class)
        public ProblemDetail handleNotFound(BookNotFoundException ex) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
            problem.setTitle("Libro no encontrado...");
            return problem;

        }

        @ExceptionHandler(MemberNotFoundException.class)
        public ProblemDetail handleNotFound(MemberNotFoundException ex) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
            problem.setTitle("Miembro no encontrado...");
            return problem;

        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ProblemDetail handleValidation(MethodArgumentNotValidException ex) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                    HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos...");
            problem.setTitle("Error de validación...");
            Map<String, String> errors = new LinkedHashMap<>();
            ex.getBindingResult().getFieldErrors()
                    .forEach(e -> errors.merge(e.getField(), e.getDefaultMessage(), (oldV, newV) -> String.format("%s; %s\n", oldV, newV)));
            problem.setProperty("errors", errors);
            return problem;
        }

}
