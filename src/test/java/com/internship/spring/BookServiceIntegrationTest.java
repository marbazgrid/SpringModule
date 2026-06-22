package com.internship.spring;

import com.internship.spring.model.Book;
import com.internship.spring.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration test for BookService.
 *
 * @SpringBootTest boots the full application context with real H2 database.
 * @Transactional rolls back all database changes after each test,
 * so tests remain isolated without manual cleanup.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
class BookServiceIntegrationTest {

    @Autowired
    private BookService bookService;

    private Book sampleBook() {
        return new Book("Test Book", "Test Author", "978-0000000001",
                LocalDate.of(2024, 1, 1), "Technology");
    }

    @Test
    void saveAndFindById() {
        Book saved = bookService.save(sampleBook());

        assertThat(saved.getId()).isNotNull();
        Optional<Book> found = bookService.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getTitle()).isEqualTo("Test Book");
    }

    @Test
    void findAll_returnsAllBooks() {
        bookService.save(sampleBook());
        bookService.save(new Book("Another Book", "Another Author", "978-0000000002",
                LocalDate.now(), "Fiction"));

        List<Book> books = bookService.findAll();
        assertThat(books).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    void findByAuthor_returnsMatchingBooks() {
        bookService.save(sampleBook());

        List<Book> found = bookService.findByAuthor("Test Author");
        assertThat(found).isNotEmpty();
        assertThat(found).allMatch(b -> b.getAuthor().contains("Test"));
    }

    @Test
    void update_changesBookFields() {
        Book saved = bookService.save(sampleBook());
        saved.setTitle("Updated Title");
        saved.setGenre("Fiction");

        Book updated = bookService.update(saved.getId(), saved);

        assertThat(updated.getTitle()).isEqualTo("Updated Title");
        assertThat(updated.getGenre()).isEqualTo("Fiction");
    }

    @Test
    void delete_removesBook() {
        Book saved = bookService.save(sampleBook());
        Long id = saved.getId();

        bookService.delete(id);

        assertThat(bookService.findById(id)).isEmpty();
    }

    @Test
    void update_withNonExistentId_throwsException() {
        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> bookService.update(999L, sampleBook()));
        assertThat(ex.getMessage()).contains("999");
    }
}
