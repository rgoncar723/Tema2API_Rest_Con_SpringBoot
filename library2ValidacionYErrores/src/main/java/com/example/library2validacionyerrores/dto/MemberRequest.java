package com.example.library2validacionyerrores.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record MemberRequest(
        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        String name,
        @NotBlank(message = "El email es obligatorio")
        @Email(message = "El email debe tener formato de correo electrónico")
        String email,
        @NotNull(message = "Hay que indicar el estado")
        Boolean active) {
        // Para detectar los nulos
}
