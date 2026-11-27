package com.example.library2crud.service;


import com.example.library2crud.model.Book;
import com.example.library2crud.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    //Ej2
    public List<Book> findAll(String author, Integer year) {
        return bookRepository.findAll().stream()
                .filter(book -> author == null || book.author().equalsIgnoreCase(author))
                .filter(book -> year == null || book.year() == year)
                .toList();
    }

    //Ej3
    public int count() {
        return bookRepository.count();
    }

    //Ej4
    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContaining(title)
                .stream()
                .filter(b -> b.title().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

}
