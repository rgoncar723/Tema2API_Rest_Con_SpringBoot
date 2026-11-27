package com.example.library2crud.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.library2crud.model.Book;
import com.example.library2crud.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {

        this.bookService = bookService;
    }

    //Ej 2
    @GetMapping
    public List<Book> getBooks(
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Integer year
    ) {
        return bookService.findAll(author, year);
    }

    //Ej 3
    @GetMapping("/count")
    public int count() {

        return bookService.count();
    }

    //Ej 4
    @GetMapping("/search")
    public List<Book> search(@RequestParam String title) {

        return bookService.searchByTitle(title);
    }

}
