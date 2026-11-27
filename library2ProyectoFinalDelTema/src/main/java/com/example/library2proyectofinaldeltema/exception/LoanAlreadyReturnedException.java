package com.example.library2proyectofinaldeltema.exception;

public class LoanAlreadyReturnedException extends RuntimeException {
    public LoanAlreadyReturnedException(Long id) {
        super(String.format("El prestamo con el id %d ya ha sido devuelto",id));
    }
}