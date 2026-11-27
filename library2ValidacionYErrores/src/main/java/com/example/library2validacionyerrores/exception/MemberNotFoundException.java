package com.example.library2validacionyerrores.exception;

public class MemberNotFoundException extends RuntimeException {
    public MemberNotFoundException(Long id) {

        super(String.format("No existe ningún miembre con id %d\n",id));
    }
}
