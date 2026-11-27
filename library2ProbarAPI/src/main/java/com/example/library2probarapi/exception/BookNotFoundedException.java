package com.example.library2probarapi.exception;

public class BookNotFoundedException extends RuntimeException {
    public BookNotFoundedException(Long id) {

        super(String.format("No existe el libro del id %d",id));
    }
}
