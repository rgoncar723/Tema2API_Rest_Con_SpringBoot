package com.example.library2proyectofinaldeltema.exception;

public class MemberNotFoundException extends RuntimeException {

    public MemberNotFoundException(Long id) {

        super(String.format("No existe ningún miembro con id %d",id));

    }
}
