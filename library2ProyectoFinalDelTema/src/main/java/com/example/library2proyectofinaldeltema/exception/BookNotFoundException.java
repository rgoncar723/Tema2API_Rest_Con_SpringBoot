package com.example.library2proyectofinaldeltema.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super(String.format("No existe ningún libro con id %d",id));

    }
}
