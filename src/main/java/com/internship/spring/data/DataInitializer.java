package com.internship.spring.data;

import com.internship.spring.model.Book;
import com.internship.spring.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * Seeds sample data only for the 'local' profile (H2 in-memory).
 * Skips seeding if data already exists to support @DirtiesContext test scenarios.
 */
@Component
@Profile("local")
@Order(1)
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final BookRepository bookRepository;

    public DataInitializer(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        if (bookRepository.count() > 0) {
            log.info("DataInitializer: data already present, skipping seed");
            return;
        }

        bookRepository.saveAll(List.of(
            new Book("Pro Spring 6",           "Iuliana Cosmina",    "978-1484286975", LocalDate.of(2023, 3,  1), "Technology"),
            new Book("Clean Code",             "Robert C. Martin",   "978-0132350884", LocalDate.of(2008, 8,  1), "Technology"),
            new Book("Effective Java",         "Joshua Bloch",       "978-0134685991", LocalDate.of(2018, 1,  6), "Technology"),
            new Book("Design Patterns",        "Gang of Four",       "978-0201633610", LocalDate.of(1994, 10,31), "Technology"),
            new Book("The Pragmatic Programmer","Andrew Hunt",        "978-0201616224", LocalDate.of(1999, 10,30), "Technology"),
            new Book("Spring in Action",       "Craig Walls",        "978-1617294945", LocalDate.of(2018, 10, 1), "Technology")
        ));

        log.info("DataInitializer: seeded {} books", bookRepository.count());
    }
}
