package com.example.library2probarapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record BookRequest(
        @NotBlank(message = "El nombre del autor no puede estar en blanco")
        String author,
        @NotBlank(message = "El libro es obligatorio")
        @Size(min = 2, max = 100, message = "El libro debe tener al menos 2 caracteres")
        String title,
        @NotNull(message = "No puede dejar este espacio en blanco")
        Integer year) {
}
