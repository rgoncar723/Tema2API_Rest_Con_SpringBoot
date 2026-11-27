package com.example.library2proyectofinaldeltema.exception;

public class MemberNotActiveException extends RuntimeException {
  public MemberNotActiveException(Long id) {
    super(String.format("El miembro con id %d no está activo",id));
  }
}
