package com.example.library2validacionyerrores.exception;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException(String email) {
        super(String.format("Ya existe un socio registrado con el correo electrónico: %s\n",  email));
    }
}