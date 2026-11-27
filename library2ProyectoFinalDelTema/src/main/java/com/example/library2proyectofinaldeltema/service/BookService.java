package com.example.library2proyectofinaldeltema.service;

import com.example.library2proyectofinaldeltema.dto.BookRequest;
import com.example.library2proyectofinaldeltema.exception.BookNotFoundException;
import com.example.library2proyectofinaldeltema.model.Book;
import com.example.library2proyectofinaldeltema.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository){
        this.bookRepository=bookRepository;
    }
    public List<Book> findAll(){
        return bookRepository.findAll();
    }
    public Book findById(Long id){
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }
    public Book create(BookRequest bookRequest){
        Book book = new Book(null, bookRequest.author(),bookRequest.tittle(),bookRequest.year());
        return bookRepository.save(book);
    }
    public Book update(Long id, BookRequest bookRequest){
        if(!bookRepository.existsById(id)){
            throw new BookNotFoundException(id);
        }
        Book book = new Book(id, bookRequest.author(), bookRequest.tittle(), bookRequest.year());
        return bookRepository.save(book);
    }
    public void delete(Long id){
        if(!bookRepository.existsById(id)){
            throw  new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
    }


    public int getCount(){
        return bookRepository.getCount();
    }

    public List<Book> findByTitle(String title) {

        return bookRepository.findsByTittle(title);
    }
}

