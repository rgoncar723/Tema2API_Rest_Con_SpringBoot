package com.example.library2proyectofinaldeltema.exception;

public class BookAlreadyLoanException extends RuntimeException {
    public BookAlreadyLoanException(Long id) {
        super(String.format("El libro con el id %d ya está prestado",id));
    }
}
