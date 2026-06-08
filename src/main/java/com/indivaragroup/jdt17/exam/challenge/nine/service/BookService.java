package com.indivaragroup.jdt17.exam.challenge.nine.service;

import com.indivaragroup.jdt17.exam.challenge.nine.model.Book;
import com.indivaragroup.jdt17.exam.challenge.nine.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository repository;

    public void addBook(Book book) {
        repository.save(book);
    }

    public Book getBook(Long id) {
        return repository.findById(id);
    }

    public List<Book> getAllBook(){
        return repository.findAll();
    }
}
