package com.example.library2proyectofinaldeltema.dto;

import jakarta.validation.constraints.NotNull;

public record LoanRequest(
        @NotNull(message = "Debes introducir el id del socio")
        Long memberId,
        @NotNull(message = "Debes introducir el id del libro")
        Long bookId
) {
}
