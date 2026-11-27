package com.example.library2proyectofinaldeltema.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MemberRequest(
        @NotBlank(message = "El nombre del socio es obligatorio")
        String name,
        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email debe tener el formato de un correo electronico. Ejemplo (pepe@dominio.com)")
        String email,
        @NotNull(message = "Active debe ser true o false")
        Boolean active
) {
}
