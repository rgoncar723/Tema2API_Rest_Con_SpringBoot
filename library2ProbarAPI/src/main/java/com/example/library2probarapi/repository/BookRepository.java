package com.example.library2probarapi.repository;

import com.example.library2probarapi.model.Book;
import org.springframework.stereotype.Repository;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class BookRepository {
    private final Map<Long, Book> bookMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public List<Book> findAll(){
        return bookMap.
                values()
                .stream()
                .toList();
    }
    public Optional<Book> findById(Long id){
        return Optional.ofNullable(bookMap.get(id));
    }
    public Optional<Book> findByAuthor(String author){
        return Optional.ofNullable(bookMap.get(author));
    }
    public Optional<Book> findByTittle(String tittle){
        return Optional.ofNullable(bookMap.get(tittle));
    }
    public void deleteById(Long id){
        bookMap.remove(id);
    }
    public boolean existsById(long id){
        return bookMap.containsKey(id);
    }
    public Book save(Book book){
        Long id = book.id() != null ? book.id() : idGenerator.incrementAndGet();
        Book saved = new Book(id, book.author(), book.tittle(), book.year());
        bookMap.put(id,saved);
        return saved;
    }
    public boolean isTittleDuplicated(String tittle){
        return bookMap.values().stream().anyMatch(b -> b.tittle().equalsIgnoreCase(tittle));
    }
}
