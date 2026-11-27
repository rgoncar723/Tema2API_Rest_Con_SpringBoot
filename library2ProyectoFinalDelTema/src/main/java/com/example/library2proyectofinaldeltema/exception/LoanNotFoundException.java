package com.example.library2proyectofinaldeltema.exception;

public class LoanNotFoundException extends RuntimeException {
    public LoanNotFoundException(Long id) {
        super(String.format("No existe ningún prestamo con id %d",id));
    }
}
