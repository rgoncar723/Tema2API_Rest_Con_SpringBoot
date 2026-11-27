package com.example.library2probarapi.exception;

public class DuplicateTittleExeption extends RuntimeException {
    public DuplicateTittleExeption(String message) {

        super(String.format("Ya existe un titulo del libro %s\n",message));
    }
}
