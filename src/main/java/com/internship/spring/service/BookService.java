package com.internship.spring.service;

import com.internship.spring.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookService {

    List<Book> findAll();

    Optional<Book> findById(Long id);

    List<Book> findByAuthor(String author);

    Book save(Book book);

    Book update(Long id, Book book);

    void delete(Long id);
}
