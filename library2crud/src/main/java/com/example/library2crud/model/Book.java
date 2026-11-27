package com.example.library2crud.model;

public record Book(
        Long id,
        String title,
        String author,
        int year) {
}