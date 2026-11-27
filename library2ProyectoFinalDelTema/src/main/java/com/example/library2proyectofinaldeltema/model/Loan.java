package com.example.library2proyectofinaldeltema.model;

import java.time.LocalDate;


public record Loan(Long id, Long memberId, Long bookId, LocalDate loanDate, LocalDate returnDate) {
}
