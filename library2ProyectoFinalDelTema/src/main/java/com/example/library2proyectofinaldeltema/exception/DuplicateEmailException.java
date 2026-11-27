package com.example.library2proyectofinaldeltema.exception;

public class DuplicateEmailException extends RuntimeException {
  public DuplicateEmailException(String email) {
    super(String.format("El email: %s ya esta registrado por un miembro", email));
  }
}

