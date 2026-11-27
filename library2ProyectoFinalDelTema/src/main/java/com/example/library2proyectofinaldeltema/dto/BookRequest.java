package com.example.library2proyectofinaldeltema.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank(message = "El nombre del autor es obligatorio")
        String author,
        @NotBlank(message = "El nombre del libro es obligatorio")
        String tittle,
        @NotNull(message = "El año es obligatorio")
        Integer year) {
}
