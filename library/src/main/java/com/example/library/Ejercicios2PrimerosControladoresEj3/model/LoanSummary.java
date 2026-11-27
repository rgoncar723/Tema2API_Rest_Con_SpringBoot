package com.example.library.Ejercicios2PrimerosControladoresEj3.model;

import com.example.library.ejercicios2PrimerosControladoresEj2.model.Member;

public record LoanSummary(Long id, Member member, Book book, String loanDate) {
}
