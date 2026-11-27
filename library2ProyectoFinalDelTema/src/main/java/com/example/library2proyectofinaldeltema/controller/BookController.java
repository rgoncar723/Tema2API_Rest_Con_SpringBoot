package com.example.library2proyectofinaldeltema.controller;

import com.example.library2proyectofinaldeltema.dto.BookRequest;
import com.example.library2proyectofinaldeltema.model.Book;
import com.example.library2proyectofinaldeltema.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {

        this.bookService = bookService;

    }
     @GetMapping
    public List<Book> findAll() {
        return bookService.findAll();

    }
    @GetMapping("/search")
    public List<Book> findByTitle(@RequestParam String title) {
        return bookService.findByTitle(title);
    }

    @GetMapping("/{id}")
    public Book findById(@PathVariable Long id) {

        return bookService.findById(id);

    }
    @GetMapping("/count")
    public int getCount() {
        return bookService.getCount();
    }

    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookRequest request) {

        Book created = bookService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();
        return ResponseEntity.created(location).body(created);

    }
    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {

        return bookService.update(id, request);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {

        bookService.delete(id);

    }
}
