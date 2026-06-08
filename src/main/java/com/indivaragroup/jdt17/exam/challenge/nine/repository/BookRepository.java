package com.indivaragroup.jdt17.exam.challenge.nine.repository;

import com.indivaragroup.jdt17.exam.challenge.nine.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();

    public void save(Book book) {
        books.add(book);
    }

    public Book findById(Long id) {
        return books.stream()
                .filter(b -> b.getId().equals(id)) // get id from lombok
                .findFirst()
                .orElse(null);
    }

    public List<Book> findAll() {
        return books;
    }
}
