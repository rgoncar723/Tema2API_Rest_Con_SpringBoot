package com.example.library2crud.repository;
import com.example.library2crud.model.Book;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BookRepository {

    private final List<Book> books = List.of(
            new Book(1L, "Cien años de soledad", "Gabriel García Márquez", 1967),
            new Book(2L, "El amor en los tiempos del cólera", "Gabriel García Márquez", 1985),
            new Book(3L, "La sombra del viento", "Carlos Ruiz Zafón", 2001),
            new Book(4L, "1984", "George Orwell", 1949),
            new Book(5L, "Rebelión en la granja", "George Orwell", 1945),
            new Book(6L, "Rayuela", "Julio Cortázar", 1963),
            new Book(7L,"El Quijote","Miguel de Cervantes",1605)
    );

    public List<Book> findAll() {
        return books;
    }

    //Ejercicio 3
    public int count() {
        return books.size();
    }

    //Ejercicio 4
    public List<Book> findByTitleContaining(String text) {
        return books;
    }
}